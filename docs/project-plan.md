# Training Center Management API — Project Execution Plan

> Living roadmap, not a claim that any unchecked work has been completed. Evidence updated: user-shared Git status, corrected H2 context smoke test, and manual Postman results reported on 2026-12-11. Update it inside the local repository at `docs/project-plan.md` after each milestone.

## Goal

Use a realistic modular-monolith Training Center API to consolidate Spring Boot Weeks 01–09, learn to implement agreed business behavior, and develop professional engineering habits: safe Git history, reproducible builds, verification, tests, documentation, code review, and clearly scoped PRs. Security and advanced topics follow only after the corresponding prerequisites.

## Evidence and current baseline

- Current branch shown: `feat/architecture-foundition` (retain as-is until current working tree is clean; do not create/switch branches casually).
- `git status` showed both staged and unstaged versions of many of the same files, including source code and YAML, and unstaged `pom.xml`. Commit would currently miss newer working-tree changes.
- Observed source names include `student/infra/persistence/StudentEntity.java`, `StudentSpringDataRepository.java`, `StudentPersistenceAdapter.java`, `StudentPersistenceMapper.java` and `common/application/PageResult.java`. Prefer current actual paths, **not** illustrative earlier paths such as `student/infrastructure/...` or `common/application/pagination/...`.
- Java sources compiled. Earlier Docker/Testcontainers test setup issue was resolved by separating the simple H2 context smoke test from container config. A later HTTP mapping typo (`/${id}` vs `/{id}`) was corrected. User reported the subsequent Maven smoke test passed. This does **not** establish automated Student business-rule coverage.
- Manual Postman checks reported passed: Create, Get By ID, Update, List/Pagination, invalid email (`400`), nonexistent student (`404`), invalid pagination size (`400`). Activate/Deactivate code, additional search/profile requirements, and any Git push/PR remain **unverified**. Local README exists; GitHub `main` version contains only the title. Local `docs/requirements.md` and design assets exist; `docs/design/conceptions1.md` is untracked.
- Previously agreed business rules: Student ACTIVE/INACTIVE; deactivation cancels PENDING enrollments only, preserving CONFIRMED. Course DRAFT/ACTIVE/ARCHIVED, positive capacity and capacity constraints; Enrollment PENDING/CONFIRMED/CANCELLED, no duplicate active enrollment, FIFO promotion after cancellation. These will be reviewed against the authoritative project requirements and updated only by explicit decisions.

## Immediate recovery checkpoint: C0 — Freeze, audit, fix environment, preserve history

1. **Freeze new feature coding** until current milestone is reviewed. Keep all current working-tree changes intact.
2. Capture actual state: `git status --short`, `git branch --show-current`, `git log --oneline --decorate -8`, `git remote -v`, `git diff HEAD --stat`, `git diff --cached --stat`, `git diff --stat`. Identify exactly which user changes are staged/unstaged and which branch owns them.
3. Audit actual class/package paths, endpoints, incomplete code and configuration. Pay special attention to whether `ActivateStudentService`, `DeactivateStudentService`, and controller endpoints are actually present; do not infer implementation from lesson examples.
4. **Compilation check:** `./mvnw.cmd clean compile` (Windows PowerShell). Classify syntax/build errors separately from runtime errors.
5. **Test configuration repair, not deletion:** inspect `src/test/java/.../TrainingCenterManagementApplicationTests.java`, `TestcontainersConfiguration.java`, and any `@Import(TestcontainersConfiguration.class)` / `@ImportTestcontainers` / `@ServiceConnection` paths. Keep simple H2 `@SpringBootTest`/`contextLoads()` independent of Docker. Reserve Postgres/Testcontainers integration tests for a distinct Docker-dependent test suite/profile. Do not claim success until `./mvnw.cmd clean test` succeeds; if unavailable, record the blocker.
6. **Manual API smoke pass:** start H2, exercise each endpoint actually implemented with valid and error requests; reproduce with local Postgres where appropriate; record exact requests/results and limitations. Don't claim a test was executed without evidence.
7. **Minimum documentation:** README (what the API does, Java/Spring versions, run commands, H2/Postgres profiles and env names), `docs/requirements.md` (agreed rules / pending rules), `docs/architecture.md` (modules, layers and numbered request flow), `docs/api.md` (only real endpoints and example responses), this plan and `.env.example` if needed. Prefer concise true docs to bulky template docs.
8. **Secrets:** `git check-ignore -v .env`, `git ls-files .env`; inspect YAML/pom/diffs for passwords, tokens, generated files, personal paths. Never commit secrets.
9. **Git checkpoint:** review `git diff --cached` and `git diff` carefully; stage the intended final versions selectively (`git add <paths>` and/or `git add -p`), verify `git diff --cached --check`, commit one or more coherent genuine slices, then push `git push -u origin HEAD` after confirming `origin`. Don't rewrite history or invent commits for missed past stages.
10. Open focused PR to default branch after the described baseline is reproducible and limitations are documented. If still partial, the PR may be clearly scoped as a foundation checkpoint; do not misrepresent deactivation as complete.

**C0 Definition of Done:** real code audited; compile and existing context smoke test green or known blocker documented; manually exercised implemented endpoints; documentation true; staged changes reviewed; at least one real commit and push confirmed; PR plan explicit.

## Development milestones (ordered by prerequisites, not arbitrary dates)

| ID | Milestone | Concepts reinforced | Deliverable + check | Current status |
|---|---|---|---|---|
| C0 | Recovery checkpoint | Git staging/index, Spring profiles, reproducible build | H2 smoke and manual API passed; docs and Git commit/push pending | **IN PROGRESS** |
| C1 | Student foundation review | DTO vs Domain vs JPA, ports/adapters, DI, `Optional`, `Page`, transactions | Audit Create, GetById, List/Pagination, Update and error cases; domain invariants; document incomplete paths | **PRESENT IN CONVERSATION; AUDIT REQUIRED** |
| C2 | Student state transitions | Domain behavior, idempotency, transaction / cross-module limits | Activate where applicable; deactivation local behavior clearly **PARTIAL** pending Enrollment orchestration | **NOT VERIFIED** |
| C3 | Week 08 architecture consolidation | Dependency Rule, inbound/outbound ports, layer boundaries, trade-offs | Architectural review + only justified refactoring; ADR if significant | **PLANNED** |
| C4 | Week 09 Testing Mindset | JUnit, Mockito when needed, unit vs integration vs MVC tests, test pyramid | Student domain, application, repository and MVC tests; CI baseline | **PLANNED** (generated context smoke test already exists) |
| C5 | Course module | DRAFT/ACTIVE/ARCHIVED, capacity, invariants, domain transitions | Course use cases with tests, docs, Git checkpoint | **PLANNED** |
| C6 | CourseSession module | Date/time constraints, ownership, persistence relationships | Session use cases, relationships and tests, docs, Git checkpoint | **PLANNED** |
| C7 | Enrollment module | Orchestration, unique active enrollment, pending/confirm/cancel, transactions | Complete Enrollment use cases, tests for success/failure, docs | **PLANNED** |
| C8 | Cross-module workflows | Student deactivation side effects; FIFO promotion; capacity races / concurrency | Atomic behavior, integration tests, transaction and concurrency proof | **PLANNED** |
| C9 | Modular monolith stabilization | Correctness, validation, indexes, errors, CI, API docs, observability | Core app review, green tests/CI, PRs merged | **PLANNED** |
| C10 | Next roadmap weeks | Spring Security, caching/performance, async/eventing, production, microservices | New features introduced as concepts require them | **FUTURE** |

**Sequencing note:** C3/C4 are learning checkpoints for already-known code before implementing complex Course/Enrollment behaviors. Once the Testing Mindset is taught, automated tests become part of every new feature, not a final deferred step. Before C4, compile/context smoke tests plus manual API smoke evidence are mandatory; business unit tests are not falsely claimed.

## Business-first feature checklist (repeat for each feature)

- [ ] **Problem and acceptance criteria:** what must the actor be able to do; valid, invalid, absent, conflict and boundary cases.
- [ ] **Domain rules:** identity, current state, invariant, transition, and side effects; mark agreed vs proposed vs deferred.
- [ ] **Audit current code:** actual class names/paths, methods, DTOs, ports, adapters, mappers, schema and tests.
- [ ] **Complete numbered flow:** request/validation -> controller -> command/query -> application service / transaction -> domain -> repository port -> persistence adapter -> JPA/DB -> mapping -> response/error. Describe *input and output types*, who calls what, Java vs Spring automatic behavior, and error path.
- [ ] **Implement coherently:** only needed new/modified files; no invented methods; no accidental unrelated refactors.
- [ ] **Verification:** compilation, relevant automated tests at current learning stage, manual API checks, database state; preserve outputs and document known problems.
- [ ] **Documentation:** update only impacted business rules, endpoint contract, setup or architectural decisions; document incomplete flows honestly.
- [ ] **Git safety:** `git status`, review unstaged + staged diffs, check secrets; meaningful commit after stable slice.
- [ ] **GitHub:** push feature branch, PR when independently reviewable, CI/review/merge before claiming merged; don't leave branches lingering without plan.
- [ ] **Close and learn:** short recap of Business Rule, relevant Concept, changes, tests actually run, docs, Git status and next dependency.

## Verification levels: don't confuse them

1. **Compile** (`.\mvnw.cmd clean compile`) — Java source compilable; no behavioral claim.
2. **Context smoke** (`.\mvnw.cmd clean test` once configured) — generated `contextLoads` can load Spring; not Student business correctness.
3. **Manual API verification** (Postman/curl) — real HTTP flow + observed DB result, but not regression automation.
4. **Domain / application unit tests** — rules and orchestration, independent of DB where possible; focus of Week 09.
5. **Persistence / integration / controller tests** — JPA mapping, transactions, API error contracts; H2 locally and Postgres/Testcontainers as appropriate.
6. **CI** — same checks executed on PR and default branch; Docker-dependent jobs need an appropriate runner.

## Documentation layout (minimal practical baseline)

```text
README.md
.env.example                  # Optional, no secrets
.gitignore
pom.xml
docs/
  project-plan.md             # This file, maintained after each checkpoint
  requirements.md             # Agreed and deferred business rules
  architecture.md             # Module boundaries and numbered flows
  api.md                      # Existing API examples and error contracts
  decisions/                  # ADRs only for significant design choices
```

## Suggested honest Git cadence

- **C0:** `chore(project): establish reproducible student foundation` (after actual validation and review; scope/message can be refined).
- **C1/C2:** `feat(student): complete status transitions` only once feature scope verified; otherwise document partial behavior in a `docs` checkpoint.
- **C3:** `refactor(architecture): clarify student module boundaries` if code changed; `docs(architecture): document module responsibilities` if documentation only.
- **C4:** `test(student): cover domain and application use cases` and a separate `ci: run Maven checks on pull requests` when CI exists.
- **C5–C8:** focused `feat(course)`, `feat(session)`, `feat(enrollment)`, `fix(...)`, `test(...)` commits and PRs.

**Never create artificial commit history or claim a green build, complete feature or successful push without actual results.**

## Current next action

**C0, current action — Review and update documentation, then perform Git safety audit.** H2 startup and manually verified Student endpoints have passed according to user. Review real source and existing design docs; add minimal accurate README/API/Architecture documentation, inspect `.env`/staged changes, and commit/push the feature branch only when staged contents are correct. Then continue Student review (C1).

## Milestone progress template

```text
Milestone:
Business scope: implemented / partial / not started
New concepts learned:
Actual files changed:
Compilation: passed / failed / not executed
Automated tests: passed / failed / not executed (count and suite)
Manual API checks: passed / failed / not executed (which endpoints)
Docs: updated / pending (paths)
Git: checked / staged / committed [hash] / pushed / PR [link] / merged
Known gaps or risks:
Next action:
```
