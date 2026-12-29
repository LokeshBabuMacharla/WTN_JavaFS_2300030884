# Day 15 — React JS (Vite), Hooks & REST API Integration

- **Student:** Macharla Lokesh Babu (`2300030884`) | **Batch:** Batch 1
- **Faculty:** S Sandeepkumar | **Module:** Frontend — React JS

## 1. Objective
Build a reactive single-page component using React `useState` and `useEffect` hooks that fetches live bus route schedules from the Spring Cloud API Gateway (`http://localhost:8090`).

## 2. Source Code Summary (`src/App.jsx`)
- Manages controlled inputs for `from` (`Vijayawada`) and `to` (`Hyderabad`).
- Triggers `fetch('http://localhost:8090/api/routes/search?from=...&to=...')` inside `useEffect` whenever cities change.
- Safely falls back to an empty array if the backend is offline.

## 3. How to Run
```powershell
npm create vite@latest react-demo -- --template react
# Replace src/App.jsx with this file, then:
cd react-demo
npm install
npm run dev
```
Open **`http://localhost:5173`** in Chrome.
