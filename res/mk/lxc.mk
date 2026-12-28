# lxc.mk - Reusable Linux Container Framework for GNU Make
# CREATED: 2026-12-01 14:27
# UPDATED: 2026-12-02 20:40
# DEPPEND: settings.mk, logging.mk

# --- Configuration ---
CONTAINER       := $(PROJECT_NAME)## LXC container name
CONTAINER_SHELL ?= /bin/sh## Shell available inside the container
BACKUP_FILE     := $(SRC_DIR)/backup/$(CONTAINER).tar.gz## Container backup archive
LXC_DIR         := $(SCRIPT_DIR)/lxc## Linux container directory
LXC_SERVICE_TARGETS := \
	lxc-start   \
	lxc-stop    \
	lxc-restart \
	lxc-enable  \
	lxc-disable
LXC_TARGETS := \
	lxc-init   \
	lxc-tunnel \
	lxc-status \
	lxc-shell  \
	lxc-logs   \
	lxc-export \
	lxc-clean

# --- Commands ---
CONTAINER_STATE = sudo lxc list '^$(CONTAINER)$$' --format csv --columns s
LXD_IS_ACTIVE   = systemctl is-active --quiet lxd.service

##@ Linux Container

.PHONY: $(LXC_SERVICE_TARGETS) $(LXC_TARGETS) lxd-start

# --- LXD Daemon ---

# Every `lxc` command needs the daemon
lxd-start:
	@if ! $(LXD_IS_ACTIVE); then \
		$(LOG_INFO) "Starting the LXD service..."; \
		sudo systemctl start lxd.service; \
	fi

lxc-start lxc-restart lxc-enable lxc-disable: lxd-start
lxc-init lxc-tunnel lxc-shell lxc-logs lxc-export lxc-clean: lxd-start

# --- Container Setup ---

lxc-init: ## Create and provision the container
	@$(LOG_INFO) "Initializing $(CONTAINER)..."
	$(LXC_DIR)/create

lxc-tunnel: ## Apply TUNNEL_PROVIDER and republish Jenkins
	$(LXC_DIR)/create --publish

# --- Container Service ---

lxc-start:   ## Start LXD and the container
lxc-stop:    ## Stop the container and LXD
lxc-restart: ## Restart the container
lxc-enable:  ## Start LXD and the container at system startup
lxc-disable: ## Do not start LXD and the container at system startup

# Starting and stopping is safe to repeat
$(LXC_SERVICE_TARGETS): lxc-%:
	@if [[ $* == stop ]] && ! $(LXD_IS_ACTIVE); then \
		$(LOG_INFO) "LXD is not running."; \
		exit 0; \
	fi; \
	state=$$($(CONTAINER_STATE)); \
	if [[ -z "$$state" ]]; then \
		if [[ $* == stop ]]; then \
			$(LOG_INFO) "$(CONTAINER) is not running."; \
			sudo systemctl stop lxd.socket lxd.service; \
			exit 0; \
		fi; \
		$(LOG_ERROR) "$(CONTAINER) not found. Run 'make lxc-init'."; \
		exit 1; \
	fi; \
	case $* in \
		start) \
			if [[ "$$state" == RUNNING ]]; then \
				$(LOG_INFO) "$(CONTAINER) is already running."; \
			else \
				$(LOG_INFO) "Starting $(CONTAINER)..."; \
				sudo lxc start $(CONTAINER); \
			fi ;; \
		stop) \
			if [[ "$$state" == RUNNING ]]; then \
				$(LOG_INFO) "Stopping $(CONTAINER)..."; \
				sudo lxc stop $(CONTAINER); \
			else \
				$(LOG_INFO) "$(CONTAINER) is not running."; \
			fi; \
			$(LOG_INFO) "Stopping the LXD service..."; \
			sudo systemctl stop lxd.socket lxd.service ;; \
		restart) \
			$(LOG_INFO) "Restarting $(CONTAINER)..."; \
			if [[ "$$state" == RUNNING ]]; then \
				sudo lxc restart $(CONTAINER); \
			else \
				sudo lxc start $(CONTAINER); \
			fi ;; \
		enable) \
			$(LOG_INFO) "Enabling $(CONTAINER) at startup..."; \
			sudo systemctl enable lxd.service; \
			sudo lxc config set $(CONTAINER) boot.autostart true ;; \
		disable) \
			$(LOG_INFO) "Disabling $(CONTAINER) at startup..."; \
			sudo lxc config set $(CONTAINER) boot.autostart false; \
			sudo systemctl disable lxd.service ;; \
	esac

# --- Container Information ---

lxc-status: ## Show the container details
	@$(LOG_INFO) "$(CONTAINER) status..."
	@if ! $(LXD_IS_ACTIVE); then \
		$(LOG_WARN) "LXD is not running."; \
	else \
		sudo lxc info $(CONTAINER); \
	fi

lxc-logs: ## Show the Jenkins publishing log (written on boot)
	sudo lxc exec $(CONTAINER) -- cat /var/log/jenkins-publish.log

# --- Container Access ---

lxc-shell: ## Open a shell inside the container
	@$(LOG_INFO) "Connecting to $(CONTAINER)..."
	sudo lxc exec $(CONTAINER) -- $(CONTAINER_SHELL)

# --- Backup ---

lxc-export: ## Export a container backup (contains secrets)
	@$(LOG_INFO) "Exporting $(CONTAINER) to $(BACKUP_FILE)..."
	mkdir -p $(dir $(BACKUP_FILE))
	sudo lxc export $(CONTAINER) $(BACKUP_FILE) --instance-only

# --- Cleanup ---

lxc-clean: ## Delete the container and orphaned veth interfaces
	@if $(call CONFIRM,Delete container $(CONTAINER)?); then \
		$(LOG_INFO) "Cleaning $(CONTAINER)..."; \
		sudo lxc delete -f $(CONTAINER); \
		ip -o link show type veth | \
			awk -F': ' '/state DOWN/ {split($$2, a, "@"); print a[1]}' | \
			xargs -r -n1 sudo ip link delete; \
	fi
