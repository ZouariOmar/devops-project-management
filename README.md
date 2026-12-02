<div align="center">

<img src="res/img/logo.jpg" width="240" alt="DevOps Project Management" />

<h1>DevOps Project Management</h1>

<h4>A Spring Boot and Angular application with a complete local CI/CD chain</h4>

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring_boot-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/angular-%23DD0031.svg?style=for-the-badge&logo=angular&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)
![Jenkins](https://img.shields.io/badge/jenkins-%23D24939.svg?style=for-the-badge&logo=jenkins&logoColor=white)
![SonarQube](https://img.shields.io/badge/sonarqube-126ED3.svg?style=for-the-badge&logo=sonarqubeserver&logoColor=white)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![Kubernetes](https://img.shields.io/badge/kubernetes-%23326ce5.svg?style=for-the-badge&logo=kubernetes&logoColor=white)
![Prometheus](https://img.shields.io/badge/prometheus-E6522C?style=for-the-badge&logo=prometheus&logoColor=white)
![Grafana](https://img.shields.io/badge/grafana-%23F46800.svg?style=for-the-badge&logo=grafana&logoColor=white)

![Version](https://img.shields.io/badge/version-1.0.0-orange?style=for-the-badge&logo=semver&logoColor=white)
![License](https://img.shields.io/badge/license-GPL3.0-green?style=for-the-badge&logo=open-source-initiative&logoColor=white)

</div>

## Table of Contents

<!--toc:start-->

- [Overview](#overview)
- [Key Features](#key-features)
- [Documentation](#documentation)
- [Quick Start](#quick-start)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)
- [Acknowledgments](#acknowledgments)

<!--toc:end-->

## Overview

The application manages companies, teams, projects and project details. Around it, this repository
automates the path from a commit to a running deployment on a single Linux machine.

![Architecture overview](res/img/overview.png)

> The diagram comes from the course brief. This implementation runs Jenkins in an LXC container
> and the workloads on K3s, instead of a VMware Ubuntu machine.

## Key Features

- **One command setup:** `make build` creates the cluster workloads and Jenkins.
- **Continuous integration:** every push builds and tests both applications.
- **Quality gate:** SonarQube blocks the pipeline before images are published.
- **Continuous delivery:** images go to Docker Hub and are deployed to K3s with `make k8s-deploy`.
- **Monitoring:** Prometheus and Grafana.

## Documentation

| Document                                   | Description                                   |
| ------------------------------------------ | --------------------------------------------- |
| [INSTALL.md](res/doc/INSTALL.md)           | Prerequisites, configuration and first setup. |
| [USAGE.md](res/doc/USAGE.md)               | Services, Make commands, tests and releases.  |
| [ARCHITECTURE.md](res/doc/ARCHITECTURE.md) | Repository layout, pipeline, deployment, API. |
| [SUPPORT.md](res/doc/SUPPORT.md)           | Common problems and how to get help.          |
| [docapi](docapi/README.md)                 | Documentation website and REST API reference. |

## Quick Start

After installing the [prerequisites](res/doc/INSTALL.md#prerequisites):

```bash
git clone https://github.com/ZouariOmar/devops-project-management.git
cd devops-project-management
cp project/.env.example project/.env   # then edit it
make build
```

The application is then available at <http://localhost:30080>.

## Contributing

Read the [contributing guide](.github/CONTRIBUTING.md), then open an issue or a pull request.

[Report an issue](https://github.com/ZouariOmar/devops-project-management/issues)

## License

Copyright (C) 2026 Zouari Omar

This program is free software: you can redistribute it and/or modify it under the terms of the GNU
General Public License as published by the Free Software Foundation, either version 3 of the
License, or (at your option) any later version. It is distributed without any warranty. See
[LICENSE](LICENSE).

## Contact

- **GitHub**: [ZouariOmar](https://github.com/ZouariOmar)
- **Email**: <zouariomar20@gmail.com>
- **LinkedIn**: [Zouari Omar](https://www.linkedin.com/in/zouari-omar)

## Acknowledgments

The original Spring Boot and Angular application is by Alaa RAMI (ESPRIT). See [AUTHORS](AUTHORS).
