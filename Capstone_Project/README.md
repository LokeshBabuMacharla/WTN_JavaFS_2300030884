# RoutePulse — Complete Online Bus Ticket Reservation System (Full-Stack)

**Student:** Macharla Lokesh Babu (`2300030884`) · KL University WTN Capstone (Project #14)

## What Is Included (100% Requirements Implemented)
### Frontend (`frontend/` — React.js + Vite + Tailwind + `react-router-dom`)
- Real URL routing: `/`, `/search`, `/checkout`, `/trips`, `/offers`, `/login`, `/admin`
- Role-based UI & protected `/admin` route (`ADMIN` / `OPERATOR`)
- `USE_LIVE_BACKEND = true` pointing to `http://localhost:8090` with automatic JWT Bearer token attachment
- Admin & Operator Management CRUD dashboard (Operators, Buses, Routes/Schedules, Bookings, Kafka Logs)
- Journey Timeline, Green Initiatives banner, SRTC cards, Top Private Travels, Rentals Quote modal, Refer & Earn modal, Most Searched Routes, Info/Directory tabs
- Seat Selection (Lower/Upper deck, Ladies-Only, boarding/dropping points), UPI/Card/NetBanking/Wallet checkout, downloadable e-ticket, Live GPS tracker modal

### Backend (`backend/` — Spring Boot 3.2.5 / Java 21 Microservices)
- `eureka-server` (`8761`) — Service Discovery
- `api-gateway` (`8090`) — Spring Cloud Gateway + global CORS
- `auth-service` (`8081`) — **Spring Security + JWT + BCrypt + RBAC (`PASSENGER`, `OPERATOR`, `ADMIN`)**
- `passenger-service` (`8082`) — JPA/MySQL Passenger CRUD
- `bus-service` (`8083`) — JPA/MySQL Operators & Buses CRUD
- `route-service` (`8084`) — JPA/MySQL Routes, Schedules CRUD & Search
- `booking-service` (`8085`) — JPA/MySQL Booking, Seat Occupancy, 85% Refund Cancel + **Kafka Producer (`booking-events`)**
- `payment-service` (`8086`) — JPA/MySQL Payment Processing & Refunds + **Kafka Producer (`payment-events`)**
- `notification-service` (`8087`) — **Kafka Consumer (`booking-events`, `payment-events`)** + Notification Audit Logs
- All 7 business microservices include: **GlobalExceptionHandler (`@RestControllerAdvice`)**, **`@Valid` validation**, **Swagger/OpenAPI (`/swagger-ui.html`)**, and **JUnit 5 + Mockito unit tests**

## Default Seeded Accounts
- **ADMIN:** `admin@routepulse.in` / `admin123`
- **OPERATOR:** `operator@routepulse.in` / `operator123`
- **PASSENGER:** `lokesh@klu.in` / `pass123`

## How to Run Locally (Step by Step)
1. **Start MySQL** (ensure `root` password matches `DB_PASSWORD`, default `root`).
2. *(Optional for live Kafka)*: `docker-compose up -d` (starts Zookeeper + Kafka on `localhost:9092`, then pass `KAFKA_AUTO_STARTUP=true` when starting `notification-service`).
3. **Start Backend** (open separate terminals in `backend/`):
   - `mvn -pl eureka-server spring-boot:run`
   - `mvn -pl api-gateway spring-boot:run`
   - `mvn -pl auth-service,passenger-service,bus-service,route-service,booking-service,payment-service,notification-service spring-boot:run` *(or run each module in its own terminal)*
4. **Run Unit Tests**: `mvn test` inside `backend/`.
5. **Start React.js Frontend**:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
   Open `http://localhost:5173`.
6. **Swagger UI Examples**:
   - Auth: `http://localhost:8081/swagger-ui.html`
   - Bus: `http://localhost:8083/swagger-ui.html`
   - Route: `http://localhost:8084/swagger-ui.html`
   - Booking: `http://localhost:8085/swagger-ui.html`
   - Payment: `http://localhost:8086/swagger-ui.html`
   - Notification: `http://localhost:8087/swagger-ui.html`
