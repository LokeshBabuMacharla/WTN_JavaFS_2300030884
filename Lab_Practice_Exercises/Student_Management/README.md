# Student Management System (Backend Microservices + React.js)

**Student:** Macharla Lokesh Babu (`2300030884`) · KL University WTN Hands-On Mini-Project

## Exact Requirements Implemented (from `HANDS-ON LAB EXERCISES.docx`)
### Backend Microservices (`backend/`)
- `eureka-server` (`8762`) — Service Discovery
- `api-gateway` (`8095`) — Spring Cloud Gateway + global CORS
- `student-service` (`8101`) — Student Registration CRUD & Search, MySQL/JPA, **Kafka Producer (`student-events`)**, Swagger, JUnit/Mockito
- `course-service` (`8102`) — Course Management CRUD, MySQL/JPA, Swagger, JUnit/Mockito
- `marks-service` (`8103`) — Marks Management CRUD + auto-grade, **Resilience4J `@CircuitBreaker` + fallback**, **Kafka Consumer (`student-events`)**, MySQL/JPA, Swagger, JUnit/Mockito
- Database script (`database/student_management_schema.sql`), Postman collection (`postman/StudentManagement.postman_collection.json`), and architecture diagram (`docs/architecture.svg`)

### React.js Frontend (`frontend/` — Vite + Tailwind + `HashRouter`)
- Required components: `Header`, `Footer`, `Welcome`, `StudentCard` (reusable props), `StudentList` (5 seeded students), `StudentDetails`
- Full API-connected CRUD: Register, Update, Delete, Search Students + Courses + Marks + Resilience4J CircuitBreaker status banner
- Loading and error states

## Quick Run Commands
1. `cd backend && mvn test` (verifies all 3 JUnit 5 + Mockito suites)
2. Package JARs: `mvn package -DskipTests`
3. Start services (Eureka `8762`, Gateway `8095`, Student `8101`, Course `8102`, Marks `8103`)
4. `cd frontend && npm install && npm run dev` → Open `http://localhost:5174`
