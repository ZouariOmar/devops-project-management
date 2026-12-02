# lxc.mk - Reusable Linux Container Framework for GNU Make
# CREATED: 2026-12-01 14:27
# UPDATED: 2026-12-01 14:27
# DEPPEND: settings.mk, logging.mk

# --- Configuration ---
CONTAINER       := $(PROJECT_NAME)## LXC container name
CONTAINER_SHELL ?= /bin/sh## Shell available inside the container
BACKUP_FILE     := $(SRC_DIR)/backup/$(CONTAINER).tar.gz## Container backup archive
LXC_DIR         := $(SCRIPT_DIR)/lxc## Linux container directory
LXC_TARGETS := \
	lxc-init     \
	lxc-start    \
	lxc-stop     \
	lxc-restart  \
	lxc-status   \
	lxc-shell    \
	lxc-logs     \
	lxc-export   \
	lxc-clean

# --- Commands ---
CONTAINER_STATE = sudo lxc list '^$(CONTAINER)$$' --format csv --columns s

##@ Linux Container

.PHONY: $(LXC_TARGETS)

# --- Container Lifecycle ---

lxc-init: ## Create and provision the container
	@$(LOG_INFO) "Initializing $(CONTAINER)..."
	$(LXC_DIR)/create

lxc-start: ## Start the container
	@state=$$($(CONTAINER_STATE)); \
	if [[ "$$state" == RUNNING ]]; then \
		$(LOG_INFO) "$(CONTAINER) is already running."; \
	elif [[ -z "$$state" ]]; then \
		$(LOG_ERROR) "$(CONTAINER) not found. Run 'make lxc-init'."; \
		exit 1; \
	else \
		$(LOG_INFO) "Starting $(CONTAINER)..."; \
		sudo lxc start $(CONTAINER); \
	fi

lxc-stop: ## Stop the container
	@state=$$($(CONTAINER_STATE)); \
	if [[ "$$state" == RUNNING ]]; then \
		$(LOG_INFO) "Stopping $(CONTAINER)..."; \
		sudo lxc stop $(CONTAINER); \
	else \
		$(LOG_INFO) "$(CONTAINER) is not running."; \
	fi

lxc-restart: ## Restart the container
	@$(MAKE) --no-print-directory lxc-stop
	@$(MAKE) --no-print-directory lxc-start

# --- Container Information ---

lxc-status: ## Show the container details
	@$(LOG_INFO) "$(CONTAINER) status..."
	sudo lxc info $(CONTAINER)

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
