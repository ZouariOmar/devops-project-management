# REST API

JSON over HTTP, with **no authentication**.

| Setup             | Base URL                     |
| ----------------- | ---------------------------- |
| Deployed on K3s   | `http://localhost:30080/api` |
| Backend run alone | `http://localhost:8080`      |

The examples use:

```bash
API=http://localhost:30080/api
```

## Common Operations

Every resource (`entreprise`, `equipe`, `projet`, `projet-detaille`) has:

| Method   | Path                      | Body   | Returns             |
| -------- | ------------------------- | ------ | ------------------- |
| `POST`   | `/{resource}/add`         | object | the saved object    |
| `PUT`    | `/{resource}/update`      | object | the saved object    |
| `DELETE` | `/{resource}/delete/{id}` | none   | empty               |
| `GET`    | `/{resource}/get/{id}`    | none   | the object or empty |
| `GET`    | `/{resource}/all`         | none   | an array            |

- Omit `id` when adding. Sending an existing `id` overwrites that record.
- `update` replaces the whole object: an omitted field is cleared.
- `get` with an unknown `id` returns `200` with an empty body, not `404`.

## Companies

`/entreprise`

| Field     | Type   |
| --------- | ------ |
| `id`      | number |
| `nom`     | string |
| `adresse` | string |

```bash
curl -X POST $API/entreprise/add -H 'Content-Type: application/json' \
  -d '{"nom": "Esprit", "adresse": "Tunis"}'
```

```json
{ "id": 1, "nom": "Esprit", "adresse": "Tunis" }
```

## Teams

`/equipe`

| Field        | Type   | Notes                                  |
| ------------ | ------ | -------------------------------------- |
| `id`         | number |                                        |
| `nom`        | string |                                        |
| `specialite` | string |                                        |
| `entreprise` | object | In requests only `{"id": 1}` is read   |

```bash
curl -X POST $API/equipe/add -H 'Content-Type: application/json' \
  -d '{"nom": "Ops", "specialite": "DevOps", "entreprise": {"id": 1}}'
```

The projects of a team are not included in responses.

| Method | Path                                                 | Effect                      |
| ------ | ---------------------------------------------------- | --------------------------- |
| `GET`  | `/equipe/by-entreprise/{entrepriseId}`               | Lists the teams of a company |
| `PUT`  | `/equipe/assign-entreprise/{equipeId}/{entrepriseId}` | Sets the company            |
| `PUT`  | `/equipe/assign-projet/{equipeId}/{projetId}`        | Adds a project              |

## Projects

`/projet`

| Field   | Type   |
| ------- | ------ |
| `id`    | number |
| `sujet` | string |

```bash
curl -X POST $API/projet/add -H 'Content-Type: application/json' \
  -d '{"sujet": "CI/CD"}'
```

## Project Details

`/projet-detaille`

| Field            | Type   | Notes        |
| ---------------- | ------ | ------------ |
| `id`             | number |              |
| `description`    | string |              |
| `technologie`    | string |              |
| `coutProvisoire` | number |              |
| `dateDebut`      | string | `YYYY-MM-DD` |

```bash
curl -X POST $API/projet-detaille/add -H 'Content-Type: application/json' \
  -d '{"description": "Pipeline", "technologie": "Jenkins", "coutProvisoire": 1500, "dateDebut": "2026-12-02"}'
```

The project is neither read from nor returned in this object. Assign it separately.

| Method | Path                                                         | Effect                         |
| ------ | ------------------------------------------------------------ | ------------------------------ |
| `GET`  | `/projet-detaille/by-projet/{projetId}`                      | Lists the details of a project |
| `PUT`  | `/projet-detaille/assign-projet/{projetDetailleId}/{projetId}` | Sets the project               |

## Errors and Pitfalls

There is no custom error handling or input validation.

- The `assign-*` endpoints expect existing ids. An unknown id causes a server error, or, for
  `assign-entreprise` and `assign-projet` on details, can clear the relation.
- Deleting a record that others still reference fails with a server error.
- Updating a team removes its project assignments.
- Updating project details removes their project.
