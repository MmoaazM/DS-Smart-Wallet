# Project Workflow Guide

This document explains the workflow and development rules we will follow during the project.

The goal of this project is not only to finish features, but also to practice real software engineering workflow similar to professional teams and companies.

---

# Branching Strategy

## Main Branches

### `main`
- Stable production-ready code only
- No direct pushes allowed

### `develop`
- Main development branch
- All completed features merge here first

---

# Feature Branches

Each issue/task must have its own branch.

## Branch Naming Convention

```bash
feature/feature-name
bugfix/bug-name
refactor/refactor-name
```

Examples:

```bash
feature/login-system
bugfix/hashmap-collision
refactor/linked-list-cleanup
```

---

# Issue Workflow

- Every task must have a GitHub Issue
- Developers should assign issues to themselves
- Issues must contain:
  - Description
  - Requirements
  - Expected behavior

---

# Pull Request Workflow

Workflow:

```text
Issue → Branch → Commit → Pull Request → Review → Merge
```

Rules:
- No direct merge to `main`
- Every PR must be reviewed
- PR should reference related issue
- Keep PRs small and focused

---

# Commit Naming Convention

Use professional commit messages:

```bash
feat: add login validation
fix: resolve queue overflow bug
docs: update workflow guide
refactor: simplify stack implementation
```

---

# Daily Developer Workflow

1. Pull latest changes from `develop`
2. Choose/assign issue
3. Create feature branch
4. Implement task
5. Commit frequently
6. Push changes
7. Open Pull Request
8. Request code review
9. Merge after approval

---

# GitHub Project Board

Issue states:

- Backlog
- To Do
- In Progress
- Review
- Done

---

# Code Review Rules

Before approving PRs:
- Review logic
- Review naming
- Check readability
- Check for unnecessary complexity
- Test functionality locally if needed

---

# Communication Rules

Each developer should:
- Give progress updates
- Report blockers early
- Ask questions when confused
- Avoid working silently for long periods

