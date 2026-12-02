# Installation

## Prerequisites

A Linux machine with `sudo` and:

- Git, GNU Make, curl, `envsubst` (gettext) and `ip` (iproute2)
- [K3s](https://k3s.io), `kubectl` and [Helm](https://helm.sh)
- [LXD](https://canonical.com/lxd), already initialised with the `lxdbr0` bridge
  (see [`project/config/lxd/preseed.yml`](../../project/config/lxd/preseed.yml))
- `ufw`
- A Docker Hub account with an access token ("Read & Write"). The two image repositories must be
  **public**.

SonarQube alone needs 2 to 4 GB of free memory.

## Using a Fork

The Jenkins job reads the repository set in
[`pipeline-job.groovy`](../../project/config/jenkins/init/pipeline-job.groovy). Change it, and
`GITHUB_REPOSITORY`, to your fork.

## Configure the Environment

```bash
cp project/.env.example project/.env
```

| Variable                  | Purpose                                                      |
| ------------------------- | ------------------------------------------------------------ |
| `CONTAINER_USER_PASSWORD` | Linux user of the Jenkins container                          |
| `JENKINS_ADMIN_PASSWORD`  | Jenkins administrator                                        |
| `GITHUB_TOKEN`            | Webhook management (optional; empty skips the webhook)       |
| `GITHUB_REPOSITORY`       | `owner/name` that receives the webhook                       |
| `DOCKERHUB_USERNAME`      | Docker Hub account                                           |
| `DOCKERHUB_TOKEN`         | Docker Hub access token                                      |
| `FRONTEND_PORT`           | NodePort of the application                                  |
| `GRAFANA_ADMIN_PASSWORD`  | Grafana administrator                                        |
| `SONAR_ADMIN_PASSWORD`    | SonarQube administrator (12+ characters, mixed)              |
| `SONAR_PORT`              | NodePort of SonarQube                                        |
| `MYSQL_ROOT_PASSWORD`     | MySQL root                                                   |
| `MYSQL_DATABASE`          | Application database                                         |
| `MYSQL_USER`              | Application database user                                    |
| `MYSQL_PASSWORD`          | Its password                                                 |
| `MYSQL_PORT`              | NodePort of MySQL                                            |

NodePorts must be between 30000 and 32767.

## First Setup

```bash
make build
```

This runs, in order:

| Step              | Result                                                    |
| ----------------- | --------------------------------------------------------- |
| `make k8s-start`  | Starts K3s                                                |
| `make k8s-init`   | Deploys Prometheus, Grafana, MySQL and SonarQube          |
| `make lxc-init`   | Creates the Jenkins container and its first pipeline run  |
| `make k8s-deploy` | Waits for the images, then deploys the application        |

`make lxc-init` asks before replacing an existing container.

## Verify the Installation

```bash
make status
```

Then open the services listed in [USAGE.md](USAGE.md#services).
