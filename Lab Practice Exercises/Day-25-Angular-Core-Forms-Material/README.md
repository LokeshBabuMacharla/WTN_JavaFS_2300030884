# Day 25 — Angular Standalone Component, Control Flow (`@if`) & Reactive Forms

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Frontend — Angular

## 1. Objective
Build a standalone Angular bus search component using `FormBuilder`, `ReactiveFormsModule`, `Validators.required`, and modern `@if` control-flow syntax.

## 2. Source Code Summary (`src/bus-search.component.ts`)
- **`standalone: true`** avoids NgModule boilerplate.
- **`this.fb.group(...)`** configures reactive validation for `from` (`Vijayawada`) and `to` (`Hyderabad`).
- Disables the **Search** button automatically while `form.invalid` is `true`, and renders feedback using **`@if (submitted)`**.

## 3. How to Run
Drop into an Angular CLI project (`ng new angular-demo`), import `BusSearchComponent` in `app.component.ts`, and run:
```powershell
ng serve
```
Open **`http://localhost:4200`** in Chrome.
