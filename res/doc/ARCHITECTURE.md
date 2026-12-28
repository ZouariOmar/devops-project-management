# Architecture

## Overview

```mermaid
flowchart LR
    Dev[git push] --> GH[GitHub]
    GH -- webhook via Cloudflare Tunnel or ngrok --> J[Jenkins - LXC container]
    J -- tests --> DB[(MySQL - K3s)]
    J -- analysis --> S[SonarQube - K3s]
    J -- images --> DH[Docker Hub]
    DH -- make k8s-deploy --> App[Frontend and backend - K3s]
    App --> DB
```

## Repository Structure

```text
Jenkinsfile          CI pipeline
Makefile             project automation (modules in res/mk)
project/
  backend/           Spring Boot REST API
  frontend/          Angular application, served by nginx
  config/            Helm values, K8s manifests, Jenkins and LXD configuration
  script/            k8s (setup, deploy), lxc (create, provision, publish), lib
res/                 documentation, images, Makefile modules
```

## Pipeline

| Stage               | Purpose                                           |
| ------------------- | ------------------------------------------------- |
| Checkout            | Fetch the repository                              |
| Build / Test        | Maven for the backend, npm for the frontend       |
| SonarQube           | Analyse both; fail if a quality gate fails        |
| Archive             | Keep the backend JAR                              |
| Build / Push Images | Tag with the commit hash and `latest`, then push  |

The pipeline does not deploy. Run `make k8s-deploy`.

## Kubernetes Workloads

| Namespace    | Workloads                    |
| ------------ | ---------------------------- |
| `app`        | Frontend, backend            |
| `database`   | MySQL                        |
| `sonarqube`  | SonarQube                    |
| `monitoring` | Prometheus, Grafana          |

## Data Model

```mermaid
erDiagram
    ENTREPRISE ||--o{ EQUIPE : has
    EQUIPE }o--o{ PROJET : works_on
    PROJET ||--o{ PROJET_DETAILLE : has
```

## REST API

The frontend calls the backend under `/api`, a prefix that the proxy removes.

| Resource           | Common endpoints                                                          |
| ------------------ | ------------------------------------------------------------------------- |
| `/entreprise`      | `POST /add`, `PUT /update`, `DELETE /delete/{id}`, `GET /get/{id}`, `/all` |
| `/equipe`          | the same, plus the endpoints below                                        |
| `/projet`          | the same                                                                  |
| `/projet-detaille` | the same, plus the endpoints below                                        |

Additional endpoints:

- `GET /equipe/by-entreprise/{entrepriseId}`
- `PUT /equipe/assign-entreprise/{equipeId}/{entrepriseId}`
- `PUT /equipe/assign-projet/{equipeId}/{projetId}`
- `GET /projet-detaille/by-projet/{projetId}`
- `PUT /projet-detaille/assign-projet/{projetDetailleId}/{projetId}`

## Known Limitations

- Updating a team removes its project assignments.
- The project chosen when saving project details is ignored, and an update clears it. Use the
  `assign-projet` endpoint.
