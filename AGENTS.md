# AGENTS

Instructions for anyone (human or agent) working in this repository. `CLAUDE.md` points here; this file is the one
source of truth.

## What this repo is

**The official Kotlin client for the Anypay REST API and its `com.anypayx` CloudEvents, generated from
[anypay-spec](https://github.com/anypay/anypay-spec).** Today it is a skeleton: build, CI, docs and a placeholder client.
Knowledge base: `orgs/anypay/` (start at `orgs/anypay/index.md`). Issues: <https://github.com/anypay/anypay-kotlin/issues>.

## Setup

```sh
# prerequisites: JDK 17 or newer (the Gradle wrapper downloads Gradle itself)
git clone https://github.com/anypay/anypay-kotlin.git && cd anypay-kotlin
```

Config: this SDK reads no environment variables. Secrets live in Bitwarden Secrets Manager or CI secrets, never in the
repo, chats, logs or docs. List env var names with `compgen -e` only; never `env`, `printenv` or cut tricks. See
[SECURITY.md](SECURITY.md).

## Commands

All from the repository root.

| Task | Command | Expected result |
|---|---|---|
| Build, test and lint | `./gradlew build` | `BUILD SUCCESSFUL` |
| Test | `./gradlew test` | every test passes |
| Lint / format check | `./gradlew ktlintCheck` | `BUILD SUCCESSFUL`, no violations |
| Format | `./gradlew ktlintFormat` | files rewritten in place |
| Try it in another project | `./gradlew publishToMavenLocal` | artifact in `~/.m2/repository/com/anypayx/` |

Run **all** of build, test and lint locally before every push.

## Green before push

- Run the full build, test and lint locally and push only when they pass.
- Push once. Never push to find out whether CI is green. CI costs money.
- Never lower coverage, skip or delete tests, or loosen lint rules to get a green run.
- If CI fails after a push, reproduce and fix it locally, then push the fix.

## The contract comes from anypay-spec

- Request and response shapes, auth schemes, money handling and event types come from anypay-spec. Do not invent an
  endpoint, field or event type here; change the spec first.
- Event types are `com.anypayx.<resource>.<action>.v<N>`. Never `com.anypay.` or bare `anypay.`.
- Money is an exact decimal type, never a float.
- When codegen lands: spec files are copied in by a sync script with the spec commit recorded in `SPEC.lock`; generated
  files are never edited by hand, and CI fails when they are stale.
- Keep the public API shaped like the sibling SDKs (anypay-go first) so docs and examples translate one to one.

## Branches and pull requests

- Branch from `main`: `<type>/<short-slug>`, for example `feat/invoices` or `fix/user-agent`.
- One concern per PR. Conventional Commit PR titles (`feat:`, `fix:`, `docs:`, `chore:`, `ci:`, `test:`, `refactor:`);
  CI checks the title.
- Every behaviour change comes with a test; every bug fix with a test that failed before the fix.
- Workers open PRs only and never merge their own. The reviewing agent merges with a squash once required checks are
  green and the change matches the issue.
- Update README, `docs/STATUS.md` and `CHANGELOG.md` (Unreleased) in the same PR that changes behaviour.

## Release

Not yet. Follow [docs/RELEASING.md](docs/RELEASING.md). Versioning: semver, starting at 0.x. Tags `vX.Y.Z`. Publishing to
a registry, creating tags or releases, and spending money all need Steven's explicit yes.

## Docs

- In this repo: README, this file, [docs/STATUS.md](docs/STATUS.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md),
  [docs/RELEASING.md](docs/RELEASING.md), [docs/decisions/](docs/decisions/), [events/README.md](events/README.md).
- In the knowledge base: `orgs/anypay/`. Search it before coding; write durable decisions back.
- README art lives in `docs/assets/` (five-colour palette on `#161616`, accent #8D5CA7 for Kotlin). Keep motion
  slow, looped, and still under `prefers-reduced-motion`.

## Do not

- Do not send email or messages to people outside this project unless Steven asked.
- Do not invent metrics, client names, features or package coordinates the project does not have.
- Do not print secrets or paste them into issues, chats, logs or docs.
- Do not publish packages, push tags or create releases without Steven's yes.
