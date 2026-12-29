# GitHub Conventions

## 1. Branches

- `main` is always deployable. No direct pushes.
- Branch from an up-to-date `main` and keep branches short-lived.
- Format: `<type>/<ticket-id>-<short-description>`, lowercase with hyphens. Omit the ticket ID if there is none.

```
feature/123-order-export-api
fix/148-duplicate-celery-task
refactor/move-sync-logic-to-service
hotfix/201-login-500
```

## 2. Commits

Follow [Conventional Commits](https://www.conventionalcommits.org/): `<type>(<scope>): <summary>`

| Type | Use for |
|---|---|
| `feat` | New feature |
| `fix` | Bug fix |
| `refactor` | Code change with no behavior change |
| `perf` | Performance improvement |
| `test` | Adding or fixing tests |
| `docs` | Documentation |
| `chore` | Dependencies, config, tooling |
| `ci` | CI/CD changes |

- Use the imperative mood ("add", not "added"), up to 72 characters, with no trailing period.
- Make one logical change per commit.
- Use the body to explain *why*. Mark breaking changes with `!` or a `BREAKING CHANGE:` footer.

```
feat(orders): add CSV export endpoint

Large exports run in Celery to avoid request timeouts.

Refs #123
```

## 3. Pull Requests

- Title follows the commit format.
- Keep PRs focused, ideally under 400 changed lines.
- Open a draft PR for early feedback.
- Require at least one approval and passing CI before merging.
- Squash and merge, then delete the branch.

### PR template

Save as `.github/pull_request_template.md`:

```markdown
## What
<!-- Short description of the change -->

## Why
<!-- Problem or ticket. Example: Closes #123 -->

## How to test
1.

## Checklist
- [ ] Tests added or updated
- [ ] Migrations included and reviewed
- [ ] New env vars or settings documented
- [ ] API changes documented
- [ ] No secrets or debug code
```

## 4. Code Review

- Respond within one working day.
- Comment on the code, not the person, and explain the reason.
- Prefix comments with `blocking:`, `suggestion:`, `question:` or `nit:`.
- The author replies to every comment. The reviewer resolves blocking ones.

## 5. Django Rules

- Business logic goes in the service layer. Views and serializers stay thin.
- Commit migrations together with their model changes.
- Never edit a migration that has been applied in a shared environment.
- Resolve migration conflicts with `makemigrations --merge` or by regenerating your unmerged migration.
- Check querysets for N+1 problems (`select_related`, `prefetch_related`).

## 6. Issues

- Title states the problem or goal clearly.
- Bugs include steps to reproduce, expected result, actual result and environment.
- Features include acceptance criteria.
- Label by type (`bug`, `feature`, `chore`) and priority (`P0` to `P3`).

## 7. Security

- Never commit `.env` files, keys, tokens or database dumps.
- Keep an up-to-date `.env.example` with placeholder values.
- If a secret is pushed, rotate it immediately. Deleting the commit is not enough.
