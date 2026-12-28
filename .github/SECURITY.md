# Security Policy

## Supported Versions

| Version | Supported          |
| ------- | ------------------ |
| 1.x.x   | :white_check_mark: |

## Reporting a Vulnerability

Do not open a public issue. Email <zouariomar20@gmail.com> with a description, the steps to
reproduce it and, if possible, a proof of concept.

## Known Limitations

This is a learning project meant for a local machine. Do not run it as a production system.

- The REST API and the web application have **no authentication**.
- Jenkins is published on the internet through a Cloudflare Quick Tunnel or an ngrok tunnel,
  protected only by its administrator password.
- The Jenkins container is privileged, in order to run Docker.
- The SonarQube pod uses a privileged init container and the embedded H2 database.
- Traffic between services is not encrypted.
- `project/.env.example` contains sample passwords. Change all of them in `project/.env`.
- `make lxc-export` produces a backup that contains secrets.

## Handling Secrets

- Keep secrets in `project/.env`, which Git ignores.
- Give tokens the narrowest scope: webhook access for GitHub, read and write for Docker Hub.
- Revoke a token immediately if it is exposed.
