# RoutePulse REST API Reference

All requests route through **Spring Cloud API Gateway**: `http://localhost:8090`

| Service | Port | Method | Endpoint | Purpose |
|---|---|---|---|---|
| `auth-service` | 8081 | POST | `/api/auth/register` | Register passenger & return JWT |
| `auth-service` | 8081 | POST | `/api/auth/login` | Login & issue Bearer JWT |
| `auth-service` | 8081 | GET | `/api/auth/me` | Fetch profile from JWT |
| `passenger-service` | 8082 | GET/PUT | `/api/passengers/{id}` | View/update profile |
| `passenger-service` | 8082 | PATCH | `/api/passengers/{id}/prime` | Toggle Pulse Prime pass |
| `passenger-service` | 8082 | POST | `/api/passengers/{id}/wallet/topup` | Add money to RoutePulse wallet |
| `bus-service` | 8083 | GET/POST | `/api/buses` | Paginated bus list / add bus |
| `bus-service` | 8083 | GET | `/api/buses/electric` | Filter EV fleet buses |
| `bus-service` | 8083 | GET/POST | `/api/operators` | Manage private & SRTC operators |
| `route-service` | 8084 | GET | `/api/routes/search?from=&to=&date=` | Search buses between cities |
| `route-service` | 8084 | GET | `/api/schedules` | List bus departure schedules |
| `booking-service` | 8085 | POST | `/api/bookings` | Book seats, apply promo, emit Kafka event |
| `booking-service` | 8085 | GET | `/api/bookings/{pnr}` | Fetch ticket details by PNR |
| `booking-service` | 8085 | GET | `/api/bookings/user/{userId}` | Passenger booking history |
| `booking-service` | 8085 | POST | `/api/bookings/{pnr}/cancel` | Cancel ticket & emit refund event |
| `payment-service` | 8086 | POST | `/api/payments/process` | Process UPI / Card / NetBanking / Wallet / BNPL |
| `payment-service` | 8086 | POST | `/api/payments/{txnId}/refund` | Mark payment as REFUNDED |
| `notification-service` | 8087 | GET | `/api/notifications` | View Kafka-consumed email/SMS logs |
