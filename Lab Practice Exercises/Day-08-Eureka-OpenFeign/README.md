# Day 08 — Eureka Service Discovery & OpenFeign Client

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Spring Cloud Discovery

## 1. Objective
Eliminate hardcoded service URLs by registering microservices with **Netflix Eureka (`8761`)** and performing declarative inter-service HTTP calls using **OpenFeign**.

## 2. Source Code Summary (`src/CourseClient.java`)
- **`@FeignClient(name = "course-service")`** resolves the target host and port dynamically from the Eureka registry.
- Declaring `@GetMapping("/api/courses")` lets Spring Cloud generate the HTTP client implementation at runtime with client-side load balancing.

## 3. Verification
Open **`http://localhost:8761`** to confirm registered instances display status **`UP`**.
