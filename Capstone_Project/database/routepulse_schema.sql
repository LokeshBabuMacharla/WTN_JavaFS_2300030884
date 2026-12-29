-- RoutePulse Complete MySQL Schema (auto-created by Spring Data JPA too)
CREATE DATABASE IF NOT EXISTS routepulse_auth;
CREATE DATABASE IF NOT EXISTS routepulse_passengers;
CREATE DATABASE IF NOT EXISTS routepulse_buses;
CREATE DATABASE IF NOT EXISTS routepulse_routes;
CREATE DATABASE IF NOT EXISTS routepulse_bookings;
CREATE DATABASE IF NOT EXISTS routepulse_payments;
CREATE DATABASE IF NOT EXISTS routepulse_notifications;

-- Note: Each microservice seeds initial Admin/Operator/Passenger users,
-- Operators, Buses, Routes, and Schedules (including Vijayawada -> Hyderabad)
-- automatically on startup via DataInitializer.java.
-- Default accounts:
--   ADMIN:     admin@routepulse.in / admin123
--   OPERATOR:  operator@routepulse.in / operator123
--   PASSENGER: lokesh@klu.in / pass123
