# Day 01 — Spring Boot REST CRUD API (Student)

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — Spring Boot REST Fundamentals

## 1. Objective
Build a RESTful CRUD web service for managing `Student` records using Spring Boot (`@RestController`, `@RequestMapping`, HTTP verb mappings) and in-memory thread-safe storage (`ConcurrentHashMap` + `AtomicLong`).

## 2. Source Code Summary (`src/StudentController.java`)
| Method | Endpoint | Annotation | Purpose |
|---|---|---|---|
| `GET` | `/api/students` | `@GetMapping` | Returns all stored student records as a JSON array |
| `POST` | `/api/students` | `@PostMapping` | Generates a unique ID (`AtomicLong`), stores the JSON payload, returns `200 OK` |
| `PUT` | `/api/students/{id}` | `@PutMapping` | Updates an existing student record or returns `404 Not Found` |
| `DELETE` | `/api/students/{id}` | `@DeleteMapping` | Removes the student by ID and returns `204 No Content` |

## 3. How to Run & Verify
```powershell
# Start your Spring Boot app, then test via PowerShell or Postman:
curl -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d '{"name":"Lokesh Babu","branch":"CSE"}'
curl http://localhost:8080/api/students
curl -X PUT http://localhost:8080/api/students/1 -H "Content-Type: application/json" -d '{"name":"Lokesh Babu","branch":"AI"}'
curl -X DELETE http://localhost:8080/api/students/1
```

## 4. Sample JSON Output
```json
{
  "id": 1,
  "name": "Lokesh Babu",
  "branch": "CSE"
}
```

## 5. Key Viva Points
- **`@RestController`** combines `@Controller` + `@ResponseBody`, automatically serializing Java objects to JSON via Jackson.
- **`ConcurrentHashMap`** prevents race conditions when multiple HTTP requests arrive concurrently.
