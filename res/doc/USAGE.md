# Usage

## Services

| Service     | Address                       | Login                                |
| ----------- | ----------------------------- | ------------------------------------ |
| Application | <http://localhost:30080>      | none                                 |
| SonarQube   | <http://localhost:30900>      | `admin` / `SONAR_ADMIN_PASSWORD`     |
| Grafana     | <http://localhost:30300>      | `admin` / `GRAFANA_ADMIN_PASSWORD`   |
| Jenkins     | `http://<container-ip>:8080`  | `zouari` / `JENKINS_ADMIN_PASSWORD`  |

Ports follow `project/.env`, except Grafana's, set in its Helm values. Find the container IP with
`make lxc-status`. The public Jenkins URL can change on every start:

```bash
sudo lxc exec devops-project-management -- cat /var/lib/jenkins/public-url
```

## Public Tunnel

Set `TUNNEL_PROVIDER` in `project/.env`, then run `make lxc-tunnel`.

| Provider      | Needs                                          | Public URL                              |
| ------------- | ---------------------------------------------- | --------------------------------------- |
| `cloudflared` | nothing (default)                              | random `trycloudflare.com` subdomain    |
| `ngrok`       | `NGROK_AUTHTOKEN`, from a free ngrok account   | assigned by ngrok, or `NGROK_DOMAIN`    |

## Makefile Commands

| Command           | Description                                     |
| ----------------- | ----------------------------------------------- |
| `make build`      | First setup                                     |
| `make start`      | Start K3s, LXD and the Jenkins container        |
| `make stop`       | Stop them. Stops **all** LXD instances          |
| `make restart`    | Stop, then start                                |
| `make status`     | Show the cluster and container state            |
| `make clean`      | Delete the container and the project namespaces |
| `make k8s-deploy` | Deploy the latest images                        |
| `make lxc-tunnel` | Apply the tunnel settings and republish Jenkins |
| `make lxc-logs`   | Show the Jenkins publishing log                 |
| `make lxc-shell`  | Open a shell in the Jenkins container           |

Run `make help` for the full list.

## Local Development

The backend needs JDK 17 or later; Lombok does not currently compile on JDK 27. It connects to
MySQL through `MYSQL_URL`, `MYSQL_USER` and `MYSQL_PASSWORD`.

```bash
cd project/backend && sh mvnw spring-boot:run     # http://localhost:8080
cd project/frontend && npm ci && npm start        # http://localhost:4200
```

## Running the Tests

```bash
cd project/backend && sh mvnw test                    # needs MySQL
cd project/frontend && npm test -- --watch=false
```

## Releasing

Releases need [git-cliff](https://git-cliff.org).

```bash
make version      # update VERSION, optionally tag
make changelog    # regenerate CHANGELOG.md
```

`make version` does not update the versions in `pom.xml`, `CITATION.cff` or the README badge.
