# Deployment

## Application

Jenkins publishes the images; deploy them to K3s with:

```bash
make k8s-deploy
```

## Documentation Site

The site is deployed to [Vercel](https://vercel.com) with its CLI (`npm i -g vercel`). Run once:

```bash
make vercel-setup
```

This logs in, links the repository to a Vercel project, sets its Root Directory to `docapi` with
Node.js 24.x, and connects Git. Every push to `main` then deploys to production, and other branches
get previews.

To deploy from your machine:

| Command               | Result                         |
| --------------------- | ------------------------------ |
| `make vercel-preview` | Preview deployment             |
| `make vercel-deploy`  | Production deployment          |
| `make vercel-list`    | Recent deployments             |
| `make vercel-logs`    | Logs of the latest production  |

The site needs no environment variable. Never add `project/.env` to Vercel.
