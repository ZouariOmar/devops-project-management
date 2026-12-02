# settings.mk - Reusable Settings Framework for GNU Make
# CREATED: 2026-10-03 13:01
# UPDATED: 2026-10-03 13:01

# --- Configuration ---
PROJECT_NAME    := devops-project-management## Project name
SRC_DIR         := project## Source code directory
SCRIPT_DIR      := $(SRC_DIR)/script## Script directory

# --- Settings ---
SHELL         = /bin/bash
.SHELLFLAGS   = -eu -o pipefail -c
.DEFAULT_GOAL = help
OS            = $(shell uname -s)

# Global Make Flags
MAKEFLAGS += --warn-undefined-variables
MAKEFLAGS += --no-builtin-rules
.SUFFIXES:
.NOTPARALLEL:
