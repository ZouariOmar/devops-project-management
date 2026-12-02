# DevOps Project Management Changelog

## [unreleased]

### Features

- *(sonarqube)* Integrate SonarQube with Jenkins & Kubernetes
- *(lxc)* Add LXD service lifecycle management
- *(ci)* Integrate SonarQube quality gate analysis
- *(k8s)* Automate frontend & backend deployment
- *(ci)* Automate Jenkins publishing & GitHub webhook setup
- *(k8s)* Add MySQL Kubernetes configuration
- *(jenkins)* Add credentials & plugin configuration
- *(helm)* Add Grafana & Prometheus configuration
- *(backend)* Externalize MySQL database configuration
- *(ci)* Add Jenkinsfile for automated build pipeline
- *(build)* Add modular `Makefile` infrastructure
- *(devops)* Initialize LXD environment & Jenkins CI pipeline

### Bug Fixes

- *(frontend)* Fix the four test blockers
- *(sonar)* Resolve SonarQube code quality issues
- *(frontend)* Remove the outdated title test
- *(ci)* Correct frontend build & test commands
- *(ci)* Update backend & frontend project paths

### Refactor

- *(frontend)* Extract shared CRUD page logic
- *(make)* Modularize LXC & Kubernetes frameworks
- *(make)* Improve lifecycle commands & cleanup
- *(infra)* Reorganize Kubernetes & Jenkins initialization
- *(config)* Reorganize infrastructure configuration files
- *(devops)* Improve Kubernetes lifecycle management

### Styling

- *(make)* Move `CONFIRM` to `logging.mk`

### Testing

- Add comprehensive backend & frontend tests
- *(backend)* Add unit tests for entity controllers

### Miscellaneous Tasks

- *(jenkins)* Build and push backend & frontend Docker images
- *(config)* Standardize MySQL environment variables
- *(jenkins)* Configure GitHub triggers & MySQL credentials
