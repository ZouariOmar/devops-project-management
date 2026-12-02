# Tutorial: From a Company to a Project

This creates one record of each kind and links them. It needs a running application and
[`jq`](https://jqlang.org).

```bash
API=http://localhost:30080/api

post() { curl -fsS -X POST "$API/$1/add" -H 'Content-Type: application/json' -d "$2" | jq .id; }

company=$(post entreprise '{"nom": "Esprit", "adresse": "Tunis"}')
team=$(post equipe "{\"nom\": \"Ops\", \"specialite\": \"DevOps\", \"entreprise\": {\"id\": $company}}")
project=$(post projet '{"sujet": "CI/CD"}')
detail=$(post projet-detaille '{"description": "Pipeline", "technologie": "Jenkins", "coutProvisoire": 1500, "dateDebut": "2026-12-02"}')

curl -fsS -X PUT "$API/equipe/assign-projet/$team/$project"
curl -fsS -X PUT "$API/projet-detaille/assign-projet/$detail/$project"

curl -fsS "$API/equipe/by-entreprise/$company" | jq
curl -fsS "$API/projet-detaille/by-projet/$project" | jq
```

The same records are visible in the web application. See the [API reference](/api) for every
endpoint.
