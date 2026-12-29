# Day 10 — Fault Tolerance with Resilience4J Circuit Breaker

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Distributed Resilience

## 1. Objective
Prevent cascading failures when a downstream microservice is slow or unreachable by wrapping inter-service calls with `@CircuitBreaker` and providing a graceful fallback method.

## 2. Source Code Summary (`src/EnrollmentService.java`)
- **`@CircuitBreaker(name = "courseService", fallbackMethod = "courseFallback")`** monitors failure rates.
- Transitions cleanly through the three Circuit Breaker states: **`CLOSED`** (normal) → **`OPEN`** (fail fast using fallback) → **`HALF_OPEN`** (test recovery).

## 3. Key Viva Points
- The fallback method signature must match the original method parameters plus a trailing `Throwable` argument.
