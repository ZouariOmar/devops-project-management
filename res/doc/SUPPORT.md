# Support

## Common Problems

| Problem                                   | What to do                                         |
| ----------------------------------------- | -------------------------------------------------- |
| `LXD unix socket ... connection refused`  | `make lxc-start`, which starts LXD                 |
| `devops-project-management not found`     | `make lxc-init`                                    |
| `lxc-init` cannot reach github.com        | Check the container network, then run it again     |
| `... is not on Docker Hub`                | Check the Jenkins build, then `make k8s-deploy`    |
| SonarQube stage fails on coverage         | Add tests for the new code                         |
| GitHub does not trigger builds            | `make lxc-logs`, then check the webhook deliveries |

## Getting Help

[Open an issue](https://github.com/ZouariOmar/devops-project-management/issues) with the matching template. Include your OS, the command you ran and
its output, without passwords or tokens.

Report security problems privately: see [SECURITY.md](../../.github/SECURITY.md).
