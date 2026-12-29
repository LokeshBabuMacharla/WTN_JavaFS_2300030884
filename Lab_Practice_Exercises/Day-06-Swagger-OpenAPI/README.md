# Day 06 — API Documentation with Springdoc OpenAPI / Swagger UI

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — API Documentation

## 1. Objective
Automatically generate interactive OpenAPI 3 documentation and a browser test console using `springdoc-openapi-starter-webmvc-ui`.

## 2. Source Code Summary (`src/OpenApiConfig.java`)
- Registers an `OpenAPI` Spring `@Bean` specifying the API **title**, **version**, and **description**.
- Once added to any Spring Boot service, Swagger UI is served automatically at **`/swagger-ui.html`** and the raw spec at **`/v3/api-docs`**.

## 3. How to Verify
Open in Chrome while any RoutePulse service is running:
- **Auth Service:** `http://localhost:8081/swagger-ui.html`
- **Route Service:** `http://localhost:8084/swagger-ui.html`
- **Booking Service:** `http://localhost:8085/swagger-ui.html`

## 4. Key Viva Points
- Swagger UI stays automatically synchronized with controller annotations (`@GetMapping`, `@PostMapping`, `@Valid` DTOs), eliminating manual doc drift.
