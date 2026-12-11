# Training Center Management API

Educational internal REST API for student, course, session, and enrollment management at a training center. The system
is being developed incrementally as a **modular monolith** to practice professional Java/Spring Boot backend engineering
and business-rule design.

> **Project status:** Student management foundation is under review. This is not a production-ready system.
> Authentication/authorization, Course, CourseSession, and Enrollment business workflows have not been verified as
> implemented.

## Technology

- Java 21; Spring Boot 4.2.0; Maven Wrapper
- Spring Web MVC, Spring Data JPA / Hibernate, Bean Validation
- H2 in-memory database for local learning/smoke checks
- PostgreSQL for local persistence (requires local configuration)
- No Docker required for the current workflow

## Available, manually verified Student endpoints

| Method | Route                         | Purpose                       |
|--------|-------------------------------|-------------------------------|
| `POST` | `/api/students`               | Create a student              |
| `GET`  | `/api/students/{id}`          | Fetch a student by ID         |
| `GET`  | `/api/students?page=0&size=5` | List students with pagination |
| `PUT`  | `/api/students/{id}`          | Update a student profile      |

Manual verification reported on 2026-12-11: create, get by ID, update, pagination, invalid email (`400`), missing
student (`404`), and invalid page size (`400`). These checks are **manual**, not an automated business test suite.
See [API documentation](docs/api.md).

`Activate/Deactivate` and cross-module enrollment side effects are **not included** in this verified API list. In
particular, student deactivation must eventually cancel pending enrollments without cancelling confirmed enrollments,
according to [requirements](docs/requirements.md).

## Run locally

### Prerequisites

- JDK 21 available as `java`/`javac`
- Maven Wrapper (included in repository)

### H2 profile (no Docker)

From the repository root in PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=h2"
```

The application uses the configuration in `src/main/resources/application.yml` and `application-h2.yml`. If the
project's active profile or properties differ, verify them before running. Typical base URL: `http://localhost:8080` (
unless configured otherwise).

### PostgreSQL profile

PostgreSQL is **optional** for the current checkpoint. Check `application-postgres.yml` and configure local connection
values securely, using environment variables where needed. Do not commit real credentials. Docker is not a prerequisite.

## Verification

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd clean test
```

The currently confirmed automated check is a Spring application-context smoke test using H2. A full Student
domain/service/integration test suite is planned for the Testing milestone; a green context test is not proof that all
business rules work.

## Architecture and project documentation

- [Requirements and business rules](docs/requirements.md) — agreed vs proposed/future rules
- [Architecture](docs/architecture.md) — layers and execution flow
- [API](docs/api.md) — verified endpoint contracts
- [Project execution plan](docs/project-plan.md) — milestones and evidence
- `docs/design/` — existing local design documents and diagrams (preserve/review before committing)

## Known scope limitations

- Only the Student endpoints listed above were manually verified for this checkpoint.
- Search and richer student profile functionality described in requirements are not yet verified.
- Student deactivation with pending-enrollment cancellation is incomplete until Enrollment orchestration exists.
- No production security or deployment readiness is claimed.
- Tests beyond application-context startup and manual API verification are not yet claimed.
