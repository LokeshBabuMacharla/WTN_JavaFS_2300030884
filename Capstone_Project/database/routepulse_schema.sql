-- =====================================================================
-- RoutePulse — Online Bus Ticket Reservation System (MySQL 8.0+)
-- Student: Macharla Lokesh Babu | Roll No: 2300030884 | Batch 1
-- Faculty: S Sandeepkumar | Project #14 (WTN Java FS Phase 2)
-- =====================================================================

CREATE DATABASE IF NOT EXISTS routepulse_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE routepulse_db;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  phone VARCHAR(15),
  role ENUM('PASSENGER','ADMIN') DEFAULT 'PASSENGER',
  prime_active BOOLEAN DEFAULT FALSE,
  wallet_balance DECIMAL(10,2) DEFAULT 2500.00,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS operators (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  operator_type ENUM('PRIVATE','SRTC') DEFAULT 'PRIVATE',
  rating DECIMAL(2,1) DEFAULT 4.5
);

CREATE TABLE IF NOT EXISTS buses (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  operator_id BIGINT NOT NULL,
  bus_number VARCHAR(30) NOT NULL UNIQUE,
  bus_name VARCHAR(140) NOT NULL,
  is_ac BOOLEAN DEFAULT TRUE,
  is_sleeper BOOLEAN DEFAULT TRUE,
  is_electric BOOLEAN DEFAULT FALSE,
  women_safe BOOLEAN DEFAULT TRUE,
  live_track BOOLEAN DEFAULT TRUE,
  total_seats INT DEFAULT 24,
  FOREIGN KEY (operator_id) REFERENCES operators(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS routes (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  source_city VARCHAR(80) NOT NULL,
  destination_city VARCHAR(80) NOT NULL,
  distance_km INT NOT NULL,
  duration_text VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS schedules (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  bus_id BIGINT NOT NULL,
  route_id BIGINT NOT NULL,
  departure_time TIME NOT NULL,
  arrival_time TIME NOT NULL,
  base_fare DECIMAL(10,2) NOT NULL,
  free_cancel BOOLEAN DEFAULT TRUE,
  FOREIGN KEY (bus_id) REFERENCES buses(id) ON DELETE CASCADE,
  FOREIGN KEY (route_id) REFERENCES routes(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS bookings (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  pnr VARCHAR(20) NOT NULL UNIQUE,
  user_id BIGINT NOT NULL,
  schedule_id BIGINT NOT NULL,
  journey_date DATE NOT NULL,
  seats_csv VARCHAR(100) NOT NULL,
  boarding_point VARCHAR(150),
  dropping_point VARCHAR(150),
  total_amount DECIMAL(10,2) NOT NULL,
  discount_amount DECIMAL(10,2) DEFAULT 0.00,
  promo_code VARCHAR(30),
  status ENUM('CONFIRMED','CANCELLED') DEFAULT 'CONFIRMED',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id),
  FOREIGN KEY (schedule_id) REFERENCES schedules(id)
);

CREATE TABLE IF NOT EXISTS payments (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  booking_id BIGINT NOT NULL,
  txn_id VARCHAR(50) NOT NULL UNIQUE,
  method ENUM('UPI','CARD','NETBANKING','WALLET','BNPL') NOT NULL,
  provider_detail VARCHAR(100),
  amount DECIMAL(10,2) NOT NULL,
  status ENUM('SUCCESS','FAILED','REFUNDED') DEFAULT 'SUCCESS',
  paid_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

CREATE TABLE IF NOT EXISTS notifications (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NULL,
  channel VARCHAR(30) DEFAULT 'EMAIL+SMS',
  event_type VARCHAR(40) NOT NULL,
  payload TEXT NOT NULL,
  sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================================
-- Sample Seed Data
-- =====================================================================

-- Note: Register a new user via POST /api/auth/register to get a real BCrypt hash.
INSERT INTO users (full_name, email, password_hash, phone, role, prime_active, wallet_balance) VALUES
('Macharla Lokesh Babu', 'lokesh@kluniversity.in', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHi7mN0T4z3f1tW3H8m7L2d5c1Q0V1uG', '9876543210', 'PASSENGER', TRUE, 3500.00),
('Ananya Sharma', 'ananya@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHi7mN0T4z3f1tW3H8m7L2d5c1Q0V1uG', '9123456789', 'PASSENGER', FALSE, 2500.00),
('RoutePulse Admin', 'admin@routepulse.in', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHi7mN0T4z3f1tW3H8m7L2d5c1Q0V1uG', '9000000000', 'ADMIN', FALSE, 0.00);

INSERT INTO operators (name, operator_type, rating) VALUES
('APSRTC Amaravati', 'SRTC', 4.5),
('RoutePulse EV Prime', 'PRIVATE', 4.8),
('Orange Travels', 'PRIVATE', 4.6),
('TGSRTC Garuda', 'SRTC', 4.4),
('Kaveri Travels', 'PRIVATE', 4.7),
('KSRTC Airavat', 'SRTC', 4.6),
('VRL Travels', 'PRIVATE', 4.5);

INSERT INTO buses (operator_id, bus_number, bus_name, is_ac, is_sleeper, is_electric, women_safe, live_track, total_seats) VALUES
(1, 'AP16Z0101', 'Scania Multi-Axle AC Semi-Sleeper', TRUE, FALSE, FALSE, TRUE, TRUE, 24),
(2, 'TS09EV2201', 'Olectra Electric AC Sleeper', TRUE, TRUE, TRUE, TRUE, TRUE, 24),
(3, 'AP39T9600', 'Volvo 9600 AC Sleeper (2+1)', TRUE, TRUE, FALSE, TRUE, TRUE, 24),
(4, 'TS09Z4402', 'Garuda Plus Multi-Axle AC', TRUE, FALSE, FALSE, TRUE, TRUE, 24),
(5, 'KA01F8810', 'Volvo 9600 Multi-Axle Sleeper', TRUE, TRUE, FALSE, TRUE, TRUE, 24),
(6, 'KA57F1204', 'Airavat Club Class Multi-Axle', TRUE, FALSE, FALSE, TRUE, TRUE, 24),
(7, 'AP31X5512', 'BharatBenz AC Sleeper', TRUE, TRUE, FALSE, TRUE, TRUE, 24);

INSERT INTO routes (source_city, destination_city, distance_km, duration_text) VALUES
('Vijayawada', 'Hyderabad', 275, '5h 15m'),
('Hyderabad', 'Vijayawada', 275, '5h 15m'),
('Hyderabad', 'Bangalore', 570, '9h 30m'),
('Visakhapatnam', 'Hyderabad', 620, '10h 45m'),
('Chennai', 'Bangalore', 350, '6h 00m'),
('Vijayawada', 'Bangalore', 660, '11h 15m');

INSERT INTO schedules (bus_id, route_id, departure_time, arrival_time, base_fare, free_cancel) VALUES
(1, 1, '06:30:00', '11:45:00', 549.00, TRUE),
(2, 1, '22:30:00', '03:45:00', 799.00, TRUE),
(3, 1, '23:00:00', '04:30:00', 899.00, TRUE),
(4, 2, '22:45:00', '04:00:00', 699.00, TRUE),
(5, 3, '21:15:00', '06:45:00', 1199.00, TRUE),
(7, 4, '20:00:00', '06:45:00', 1299.00, TRUE),
(6, 5, '07:00:00', '13:00:00', 649.00, TRUE);

INSERT INTO bookings (pnr, user_id, schedule_id, journey_date, seats_csv, boarding_point, dropping_point, total_amount, discount_amount, promo_code, status) VALUES
('RP482910', 1, 2, '2026-12-29', 'L7,L8', 'Benz Circle (22:30)', 'Gachibowli (03:45)', 1448.00, 150.00, 'PULSE150', 'CONFIRMED');

INSERT INTO payments (booking_id, txn_id, method, provider_detail, amount, status) VALUES
(1, 'TXN-RP9012AB', 'UPI', 'lokesh@ybl (PhonePe)', 1448.00, 'SUCCESS');

INSERT INTO notifications (user_id, channel, event_type, payload) VALUES
(1, 'EMAIL+SMS', 'BOOKING_CONFIRMED', '{"event":"BOOKING_CONFIRMED","pnr":"RP482910","seats":"L7,L8","amount":1448.00}');

-- =====================================================================
-- Quick Verification Queries (run in MySQL Workbench for screenshots)
-- =====================================================================
SHOW TABLES;
SELECT r.source_city, r.destination_city, b.bus_name, o.name AS operator, s.departure_time, s.base_fare
FROM schedules s
JOIN routes r ON s.route_id = r.id
JOIN buses b ON s.bus_id = b.id
JOIN operators o ON b.operator_id = o.id;
