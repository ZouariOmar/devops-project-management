# Development

## Run the Applications

See [Local Development](/usage#local-development) and [Running the Tests](/usage#running-the-tests).

## Backend Layout

| Package      | Contents                       |
| ------------ | ------------------------------ |
| `controller` | REST endpoints                 |
| `dto`        | Request bodies                 |
| `service`    | Interfaces and implementations |
| `repository` | Spring Data JPA repositories   |
| `entity`     | JPA entities                   |

## Frontend Layout

| Folder              | Contents                                        |
| ------------------- | ----------------------------------------------- |
| `pages/`            | One component per screen                        |
| `pages/crud-page.ts` | List, form and delete logic shared by the pages |
| `services/`         | HTTP calls                                      |
| `models/`           | Types                                           |

## Quality Gate

SonarQube analyses `devops-backend` and `devops-frontend`. New code needs at least 80% coverage and
at most 3% duplicated lines.

## This Documentation

The site is in `docapi/`. The installation, usage, architecture and support pages come from
`res/doc/`, so edit them there.

```bash
make docs-dev    # preview with hot reload
make docs        # production build
```
