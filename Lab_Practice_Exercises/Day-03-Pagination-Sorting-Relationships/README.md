# Day 03 — Pagination, Sorting & Entity Relationships

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — Advanced Spring Data JPA

## 1. Objective
Implement server-side pagination and dynamic sorting on `Student` queries using `PageRequest` and `Sort`, alongside JPA entity relationship concepts (`1:1`, `1:N`, `M:N`).

## 2. Source Code Summary (`src/PagedStudentController.java`)
- Endpoint: **`GET /api/v2/students?page=0&size=5&sortBy=name`**
- Uses `PageRequest.of(page, size, Sort.by(sortBy).ascending())` passed to `repo.findAll(...)`.
- Returns a Spring **`Page<Student>`** object containing `content`, `totalElements`, `totalPages`, `number`, and `size`.

## 3. Sample Paginated JSON Response
```json
{
  "content": [{ "id": 1, "name": "Ananya", "email": "ananya@klu.in" }],
  "totalElements": 12,
  "totalPages": 3,
  "size": 5,
  "number": 0
}
```

## 4. Key Viva Points
- Pagination avoids loading thousands of rows into memory at once, improving latency and reducing DB load.
- Entity relationships used in Student Management: `@ManyToOne` (`Course` → `Operator`, `Schedule` → `Route`).
