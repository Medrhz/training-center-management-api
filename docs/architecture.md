# Architecture — Current Student Foundation

**Type:** educational modular monolith with logical module boundaries. **Status:** source structure observed from local Git screenshots; implementation details remain subject to review against current local files.

## Directory overview

```text
src/main/java/com/example/trainingcentermanagement/
├── common/
│   ├── api/error/
│   │   ├── ApiErrorResponse.java
│   │   └── GlobalExceptionHandler.java
│   └── application/
│       └── PageResult.java
└── student/
    ├── api/
    │   ├── StudentController.java
    │   └── dto/...
    ├── application/
    │   ├── CreateStudentService.java
    │   ├── GetStudentService.java
    │   ├── ListStudentsService.java
    │   ├── UpdateStudentService.java
    │   ├── command/...
    │   ├── exception/...
    │   └── port/StudentRepository.java
    ├── domain/
    │   ├── Student.java
    │   ├── StudentStatus.java
    │   └── exception/InvalidStudentException.java
    └── infra/persistence/
        ├── StudentEntity.java
        ├── StudentPersistenceMapper.java
        ├── StudentRepositoryAdapter.java
        └── StudentSpringDataRepository.java
```

Note: This is based on **actual filenames shown** in local Git status, not generic package templates. Review method bodies before relying on specific implementation behavior.

## Layers and responsibilities

- **API:** HTTP endpoints, request validation and DTO mapping. It must not implement persistence logic.
- **Application:** use-case orchestration, transaction boundaries, dependencies on ports, and not-found behavior.
- **Domain:** student identity, state and business invariants independent of Spring Data/JPA.
- **Application port:** `StudentRepository` represents persistence operations needed by application logic without exposing the database implementation.
- **Infrastructure:** adapter, mapper, JPA entity and Spring Data repository translate between domain and database concerns.
- **Common:** shared API error representation and technology-neutral pagination result.

## Numbered HTTP execution flow

Example: `GET /api/students/{id}`

1. HTTP request reaches `StudentController`; Spring MVC binds the path parameter to `Long id`.
2. Controller invokes `GetStudentService.execute(id)`.
3. Service invokes the `StudentRepository` port `findById(id)`.
4. `StudentRepositoryAdapter` implements the port and delegates to `StudentSpringDataRepository`.
5. JPA/Hibernate reads `StudentEntity` from the configured database.
6. `StudentPersistenceMapper` translates a persistence entity into the `Student` domain model.
7. Service returns the domain model or throws `StudentNotFoundException` for missing IDs.
8. Controller maps domain data into `StudentResponse`; Spring MVC serializes it to JSON.
9. Exception advice handles relevant failures and returns HTTP errors where configured.

The return path is just as important as the request path: database entity → domain object → HTTP DTO.

## Architecture decisions / constraints

- Domain objects and JPA entities have distinct purposes; do not expose persistence objects as REST DTOs.
- Keep transaction orchestration in application services.
- Student deactivation has a future cross-module requirement: cancel only pending enrollments and preserve confirmed ones. Changing Student status alone does not complete that use case.
- Docker, distributed services and microservice orchestration are **not** in the current technical scope.
- The detailed business specification lives in `requirements.md`; existing diagrams remain under `design/`.

## Verification gaps

- Automatic domain/service/controller integration tests are not yet claimed.
- Verify existence of activate/deactivate services and endpoint mappings against current source before documenting them as delivered.
- Revisit architecture at the dedicated architecture review milestone rather than refactoring without reason.
