# Contributing to devops-project-management

Thanks for taking the time to contribute! By participating, you agree to follow the
[Code of Conduct](CODE_OF_CONDUCT.md).

## Questions, Bugs and Ideas

Search the [existing issues](https://github.com/ZouariOmar/devops-project-management/issues) first, then open one using the matching template.
Security problems go by email: see [SECURITY.md](SECURITY.md).

## Making a Change

1. Fork the repository and create a branch from `main`.
2. Set up the project: see [INSTALL.md](../res/doc/INSTALL.md).
3. Make the change, with tests.
4. Run the tests: see [USAGE.md](../res/doc/USAGE.md#running-the-tests).
5. Open a pull request.

The pipeline fails if the SonarQube quality gate fails, which includes coverage of new code below
80%.

## Style

- Follow [`.editorconfig`](../.editorconfig).
- Scripts, manifests and configuration files start with a header block; keep it up to date.
- Add every new variable to `project/.env.example`.

## License

Contributions are released under the [GNU GPL v3.0 or later](../LICENSE).

## Commit Messages

Follow the [commit convention](commit_convention.md). `CHANGELOG.md` is generated from these
messages with `make changelog`.
