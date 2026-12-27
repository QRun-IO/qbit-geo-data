# qbit-geo-data

Level: Installed by others

## Before editing

Read [README.md](README.md) for setup and conventions on this branch.
Apply the existing project instructions in [CLAUDE-NOTES.md](CLAUDE-NOTES.md).
Edit the notes when project rules change. Keep `CLAUDE.md` as the single `@AGENTS.md` import.

## Where to work

Key files and directories include `qbit-geo-data-core/`, `tools/`.
Use small, reproducible geography fixtures for checks. Keep bulk datasets out of the diff.

## Checks

Check active profiles in `pom.xml` and use the test procedure for the affected module.
Update `CHANGELOG.md` for user-visible changes.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

This branch has no root Maven wrapper. Check its Maven and JDK requirements before building.
