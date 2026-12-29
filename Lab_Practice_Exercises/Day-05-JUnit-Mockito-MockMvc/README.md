# Day 05 — Unit Testing with JUnit 5, Mockito & MockMvc

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — Automated Testing

## 1. Objective
Verify courseiness logic in isolation without starting MySQL or Tomcat by mocking repositories with Mockito and asserting outcomes with JUnit 5.

## 2. Source Code Summary (`src/StudentServiceTest.java`)
- Uses `Mockito.mock(StudentRepository.class)` to stub database calls.
- Configures return behavior via `when(repo.findById(1L)).thenReturn(Optional.of(s))`.
- Verifies output using `assertEquals("Lokesh Babu", ...)`.

## 3. How to Run
```powershell
mvn clean test
```
Expected result in terminal: **`Tests run: 1, Failures: 0, Errors: 0 — BUILD SUCCESS`**.

## 4. Key Viva Points
- **Unit tests** run in milliseconds because Mockito replaces real I/O (MySQL, Kafka, HTTP).
- Real Student Management tests live in `student-service/src/test/.../StudentServiceTest.java` and `marks-service/src/test/.../MarksServiceTest.java`.
