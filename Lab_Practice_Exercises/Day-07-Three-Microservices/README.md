# Day 07 — Monolith to 3 Microservices (Ports `8081`, `8082`, `8083`)

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Microservices Architecture

## 1. Objective
Decompose a single monolithic application into independently deployable Spring Boot microservices running on separate ports (`8081` Student, `8082` Course, `8083` Enrollment).

## 2. Source Code Summary (`src/CourseController.java`)
- Exposes **`GET /api/courses`** returning structured JSON objects (`id`, `title`, `credits`).
- Demonstrates domain isolation: each service owns its controllers, models, and runtime port.

## 3. Sample Response
```json
[
  { "id": 101, "title": "Spring Boot Microservices", "credits": 4 },
  { "id": 102, "title": "React JS Full Stack", "credits": 3 }
]
```

## 4. Key Viva Points
- Independent scaling: in RoutePulse, `route-service` (heavy search reads) can scale independently from `payment-service`.
