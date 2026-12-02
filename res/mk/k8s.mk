# k8s.mk - Reusable Kubernetes Framework for GNU Make
# CREATED: 2026-12-01 14:27
# UPDATED: 2026-12-01 14:27
# DEPPEND: settings.mk, logging.mk

# --- Configuration ---
K8S_DIR             := $(SCRIPT_DIR)/k8s## K8s directory
K8S_NAMESPACES      := monitoring database app sonarqube## Namespaces created by the project
K8S_SERVICE_TARGETS := \
	k8s-start \
	k8s-stop \
	k8s-restart \
	k8s-enable \
	k8s-disable
K8S_TARGETS := \
	k8s-init \
	k8s-deploy \
	k8s-status \
	k8s-services \
	k8s-logs \
	k8s-clean

# --- Commands ---
KUBECTL := sudo k3s kubectl

##@ K8s (K3s)

.PHONY: $(K8S_SERVICE_TARGETS) $(K8S_TARGETS)

k8s-start:   ## Start the K3s service
k8s-stop:    ## Stop the K3s service
k8s-restart: ## Restart the K3s service
k8s-enable:  ## Start K3s at system startup
k8s-disable: ## Do not start K3s at system startup

$(K8S_SERVICE_TARGETS): k8s-%:
	@$(LOG_INFO) "K3s service: $*..."
	sudo systemctl $* k3s

k8s-init: ## Deploy the monitoring, database and SonarQube workloads
	@$(LOG_INFO) "Initializing the K8s workloads..."
	$(K8S_DIR)/setup

k8s-deploy: ## Deploy or update the frontend and backend (waits for the images)
	@$(LOG_INFO) "Deploying the application..."
	$(K8S_DIR)/deploy

k8s-status: ## Show the K3s service, nodes, namespaces and pods
	@$(LOG_INFO) "Checking the Kubernetes cluster..."
	@if ! systemctl is-active --quiet k3s; then \
		$(LOG_WARN) "K3s is not running."; \
	else \
		$(KUBECTL) get nodes; \
		$(KUBECTL) get namespaces; \
		$(KUBECTL) get pods -A; \
	fi

k8s-services: ## List all Kubernetes services
	$(KUBECTL) get services -A

k8s-logs: ## Follow the K3s service logs
	sudo journalctl -u k3s -f

k8s-clean: ## Delete the project namespaces and their data
	@if $(call CONFIRM,Delete namespaces $(K8S_NAMESPACES) and their data?); then \
		$(KUBECTL) delete namespace $(K8S_NAMESPACES) --ignore-not-found; \
	fi
