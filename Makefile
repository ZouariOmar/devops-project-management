# ==================================================================================
# .FILE
#   Makefile
#
# .SYNOPSIS
#   Project lifecycle commands
#
# .DESCRIPTION
#   Builds, starts, stops and cleans the K3s workloads and the Jenkins LXC
#   container. Starting and stopping is safe to repeat.
#   Reusable targets come from `res/mk/`.
#
# .USAGE
#   make help
#   make build
#   make start | stop | restart
#
# .PARAMETER
#   N/A
#
# .INPUTS
#   project/.env, created from project/.env.example if missing.
#
# .OUTPUTS
#   Depends on the target.
#
# .NOTES
#   Version       : 1.0
#   Author        : @ZouariOmar (zouariomar20@gmail.com)
#   Created       : 2026-11-18
#   Changelog     : e1e38b7
# ==================================================================================
include res/mk/colors.mk \
	res/mk/settings.mk     \
	res/mk/logging.mk      \
	res/mk/lxc.mk          \
	res/mk/k8s.mk          \
	res/mk/versioning.mk   \
	res/mk/vercel.mk       \
	res/mk/envirement.mk   \
	res/mk/fix.mk          \
	res/mk/help.mk

##@ General

.PHONY: all build start stop restart status clean

all: start

build: k8s-start k8s-init lxc-init k8s-deploy ## Build and deploy the project (first setup)

start: k8s-start lxc-start ## Start the project

stop: lxc-stop k8s-stop ## Stop the project

restart: stop start ## Restart the project

status: k8s-status lxc-status ## Check the project status

clean: lxc-clean k8s-clean ## Delete the container and the namespaces
