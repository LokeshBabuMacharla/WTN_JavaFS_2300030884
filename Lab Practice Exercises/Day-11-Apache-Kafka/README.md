# Day 11 — Event-Driven Messaging with Apache Kafka

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Asynchronous Messaging

## 1. Objective
Decouple producer and consumer services using Apache Kafka topics (`student-events` in this lab; `booking-events` in RoutePulse).

## 2. Source Code Summary (`src/StudentEventKafka.java`)
- **Producer:** `KafkaTemplate<String, String>.send("student-events", msg)` publishes asynchronously.
- **Consumer:** `@KafkaListener(topics = "student-events", groupId = "wtn-group")` listens and processes incoming events immediately.

## 3. Key Viva Points
- In RoutePulse, **`booking-service` (`8085`)** publishes `BOOKING_CONFIRMED` / `BOOKING_CANCELLED` to `booking-events`, and **`notification-service` (`8087`)** persists them to MySQL `notifications` without blocking the passenger checkout response.
