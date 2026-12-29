# Day 06 — API Documentation with Springdoc OpenAPI / Swagger UI

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — API Documentation

## 1. Objective
Automatically generate interactive OpenAPI 3 documentation and a browser test console using `springdoc-openapi-starter-webmvc-ui`.

## 2. Source Code Summary (`src/OpenApiConfig.java`)
- Registers an `OpenAPI` Spring `@Bean` specifying the API **title**, **version**, and **description**.
- Once added to any Spring Boot service, Swagger UI is served automatically at **`/swagger-ui.html`** and the raw spec at **`/v3/api-docs`**.

## 3. How to Verify
Open in Chrome while any Student Management service is running:
- **Auth Service:** `http://localhost:8101/swagger-ui.html`
- **Route Service:** `http://localhost:8101/swagger-ui.html`
- **Marks Service:** `http://localhost:8103/swagger-ui.html`

## 4. Key Viva Points
- Swagger UI stays automatically synchronized with controller annotations (`@GetMapping`, `@PostMapping`, `@Valid` DTOs), eliminating manual doc drift.
