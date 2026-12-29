# Day 04 — Custom Exceptions, `@ControllerAdvice` & `@Valid`

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — Defensive API Design

## 1. Objective
Replace default Spring Whitelabel stack traces with clean, structured JSON error responses for validation failures (`400 Bad Request`) and missing resources (`404 Not Found`).

## 2. Source Code Summary (`src/GlobalExceptionHandler.java`)
- **`@RestControllerAdvice`** intercepts exceptions globally across all controllers.
- **`MethodArgumentNotValidException`** handler collects field-level messages from Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Email`) into a `{ field: message }` JSON map with HTTP `400`.
- **`ResourceNotFoundException`** handler returns HTTP `404` with a clear `{ "error": "..." }` body.

## 3. Sample Error Response (`400 Bad Request`)
```json
{
  "email": "Valid email is required",
  "name": "Full name is required"
}
```

## 4. Key Viva Points
- Centralizing error handling avoids duplicating `try/catch` blocks inside every controller method.
- The exact same pattern is implemented across all **3 microservices** in `Capstone Project/backend/`.
