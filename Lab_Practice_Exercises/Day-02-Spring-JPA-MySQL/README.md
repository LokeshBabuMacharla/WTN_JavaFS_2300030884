# Day 02 — Spring Data JPA + MySQL (`studentdb`)

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Backend — Persistence Layer

## 1. Objective
Map a Java POJO (`Student`) to a relational MySQL table (`students`) using Jakarta Persistence (JPA) annotations and Spring Data JPA (`JpaRepository`).

## 2. Source Code Summary (`src/Student.java`)
- **`@Entity` & `@Table(name = "students")`** bind the class to the `students` table in MySQL (`studentdb`).
- **`@Id` & `@GeneratedValue(strategy = GenerationType.IDENTITY)`** delegate primary key auto-increment to MySQL.
- **`@Column(nullable = false)`** and **`@Column(unique = true, nullable = false)`** enforce schema constraints on `name` and `email`.

## 3. Required `application.yml` Settings
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true
    username: root
    password: ${DB_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

## 4. Verification SQL (MySQL Workbench)
```sql
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;
SHOW TABLES;
SELECT * FROM students;
```

## 5. Key Viva Points
- **`ddl-auto: update`** automatically creates/alters tables to match `@Entity` classes during development.
- **`JpaRepository<Student, Long>`** provides CRUD, pagination, and sorting methods without writing boilerplate SQL.
