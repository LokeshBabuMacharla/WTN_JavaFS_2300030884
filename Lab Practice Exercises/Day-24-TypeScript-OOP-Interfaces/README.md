# Day 24 — TypeScript Basics, OOP, Interfaces & Modules

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Frontend — TypeScript

## 1. Objective
Model domain entities with compile-time type safety using TypeScript `interface`, `class`, parameter properties, and strongly typed method signatures.

## 2. Source Code Summary (`src/booking.ts`)
- Defines **`export interface Ticket`** (`pnr`, `passenger`, `from`, `to`, `fare`).
- Implements **`export class BusTicket implements Ticket`** with a `summary(): string` method.
- Instantiates a Vijayawada → Hyderabad sample ticket (`RP482910`) and logs the formatted summary.

## 3. How to Run & Expected Output
```powershell
npx ts-node src/booking.ts
```
Output:
```text
[RP482910] Lokesh Babu: Vijayawada -> Hyderabad (INR 799)
```
