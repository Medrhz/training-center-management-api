# API Reference — Verified Student Foundation

**Status:** manual verification reported 2026-12-11. Only the endpoints below are claimed to be verified. Base URL (typical local configuration): `http://localhost:8080`.

## Create student

`POST /api/students`

```json
{
  "fullName": "Youssef Amrani",
  "email": "youssef@example.com",
  "phone": "0612345678"
}
```

Expected success: `201 Created`, response DTO `CreateStudentResponse` containing an assigned `id` (for example `{"id":1}`). The example ID is illustrative.

Validation: blank `fullName`, blank/invalid `email` should be rejected. Invalid email was manually verified to return `400 Bad Request`.

## Get student by ID

`GET /api/students/{id}`

Expected success: `200 OK`, `StudentResponse` containing `id`, `fullName`, `email`, `phone`, and `status`.

Example response shape (illustrative):

```json
{
  "id": 1,
  "fullName": "Youssef Amrani",
  "email": "youssef@example.com",
  "phone": "0612345678",
  "status": "ACTIVE"
}
```

If the student does not exist, expected `404 Not Found` (manually verified for a missing ID).

## List students with pagination

`GET /api/students?page=0&size=5`

Expected success: `200 OK`. The `StudentPageResponse` includes `content` (list of `StudentResponse`) and metadata `page`, `size`, `totalElements`, `totalPages`.

- `page`: zero-based page index.
- `size`: requested number of items per page.
- The codebase uses ascending ID order in the persistence adapter; confirm against actual source when refactoring.
- An invalid `size=0` was manually verified to return `400 Bad Request`.

## Update student

`PUT /api/students/{id}`

```json
{
  "fullName": "Youssef El Amrani",
  "email": "youssef.updated@example.com",
  "phone": "0612345678"
}
```

Expected success: `200 OK`, updated `StudentResponse`. The update should preserve student identity and status; verify these invariants again in automated tests when the Testing milestone starts.

## Error responses

The project contains `ApiErrorResponse` and `GlobalExceptionHandler`. The response model is intended to convey `status`, `message`, and `errors`. Validate the exact serialized JSON against the local handler for each error scenario. Do not assume every error uses identical wording.

## Not yet part of this verified API contract

Student activate/deactivate operations, search, Course, CourseSession, and Enrollment endpoints have not been marked verified here. The [requirements document](requirements.md) is the authoritative agreed future business scope, not proof of implementation.
