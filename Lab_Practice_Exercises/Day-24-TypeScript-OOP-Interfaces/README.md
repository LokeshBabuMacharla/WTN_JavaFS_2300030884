# Day 24 — TypeScript Basics, OOP, Interfaces & Modules

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Frontend — TypeScript

## 1. Objective
Model domain entities with compile-time type safety using TypeScript `interface`, `class`, parameter properties, and strongly typed method signatures.

## 2. Source Code Summary (`src/student.ts`)
- Defines **`export interface StudentRecord`** (`rollNumber`, `passenger`, `from`, `to`, `fare`).
- Implements **`export class CourseStudentRecord implements StudentRecord`** with a `summary(): string` method.
- Instantiates a CSE → CS301 sample student record (`2300030884`) and logs the formatted summary.

## 3. How to Run & Expected Output
```powershell
npx ts-node src/student.ts
```
Output:
```text
[2300030884] Lokesh Babu: CSE -> CS301 (INR 799)
```
