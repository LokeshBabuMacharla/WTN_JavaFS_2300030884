# RoutePulse — Online Bus Ticket Reservation System

**WTN Java FS Phase 2 — Capstone Project (#14)**

- **Student Name:** Macharla Lokesh Babu
- **Roll Number:** `2300030884`
- **Batch:** Batch 1
- **Faculty:** S Sandeepkumar
- **Official Case Study:** Vijayawada → Hyderabad Intercity Corridor

## Architecture Overview
![RoutePulse Architecture](docs/architecture.svg)

`RoutePulse Frontend (VS Code Live Server :5500)` → `Spring Cloud API Gateway (:8090)` → `Eureka Discovery (:8761)` → **7 Microservices** → `MySQL 8 (routepulse_db)` + `Apache Kafka (booking-events)`

## Microservices Port Matrix
| Component | Port | Responsibility |
|---|---|---|
| `eureka-server` | `8761` | Service Discovery Registry |
| `api-gateway` | `8090` | Unified routing + global CORS |
| `auth-service` | `8081` | Spring Security, BCrypt, JWT generation & validation |
| `passenger-service` | `8082` | Passenger profiles, Prime Pass, wallet top-up |
| `bus-service` | `8083` | Private & SRTC operators, buses, pagination/sorting |
| `route-service` | `8084` | Route search (`from`/`to`/`date`) & schedules |
| `booking-service` | `8085` | Seat conflict check, PNR, promos, cancellation, Kafka producer |
| `payment-service` | `8086` | UPI, Card, NetBanking, Wallet, BNPL payments & refunds |
| `notification-service` | `8087` | Kafka `booking-events` consumer & notification audit log |

## How to Run Locally in VS Code

### 1. Start MySQL & (Optional) Kafka
- **Option A (MySQL Workbench):** Open `database/routepulse_schema.sql` and execute it to create `routepulse_db` with all tables and seed rows.
- **Option B (Docker Compose):**
  ```powershell
  cd "Capstone Project/backend"
  docker compose up -d
  ```

### 2. Build & Run Spring Boot Backend
```powershell
cd "Capstone Project/backend"
mvn clean test
mvn clean package -DskipTests
```
Start all services in order using the helper script:
```powershell
./run-all.ps1
```
Verify all 7 services show `UP` at **http://localhost:8761**.

### 3. Run Frontend in VS Code
Open `Capstone Project/frontend/index.html` with the **Live Server** extension (`http://127.0.0.1:5500`) or:
```powershell
cd "Capstone Project/frontend"
npx serve -l 5500 .
```
To switch from in-browser preview mode to live Spring Boot Gateway calls, open `frontend/api-config.js` and set:
```js
USE_LIVE_BACKEND: true
```

### 4. Test APIs with Postman
Import both files from `postman/`:
1. `RoutePulse.postman_collection.json`
2. `RoutePulse.local.postman_environment.json`

Run requests sequentially (`Register` → `Login` → `Search` → `Create Booking` → `Process UPI Payment` → `Cancel`). The collection automatically saves `jwtToken`, `pnr`, and `txnId`.
