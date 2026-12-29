# Day 09 — Spring Cloud API Gateway Routing (`8095`)

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Spring Cloud Edge Routing

## 1. Objective
Expose a single unified entry point (`http://localhost:8095`) for all frontend and Postman requests, forwarding paths to backend microservices using Eureka logical names (`lb://`).

## 2. Source Code Summary (`src/application.yml`)
- Routes `/api/students/**` → `lb://student-service`
- Routes `/api/courses/**` → `lb://course-service`
- `lb://` triggers Spring Cloud LoadBalancer automatically across registered Eureka instances.

## 3. Key Viva Points
- In Student Management, the Gateway (`8095`) also enforces **Global CORS** so VS Code Live Server (`http://localhost:5174`) can call all **3 microservices** seamlessly.
