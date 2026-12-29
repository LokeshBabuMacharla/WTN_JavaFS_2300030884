import React, { useEffect, useState } from "react";

export default function App() {
  const [routes, setRoutes] = useState([]);
  const [from, setFrom] = useState("Vijayawada");
  const [to, setTo] = useState("Hyderabad");

  useEffect(() => {
    fetch(`http://localhost:8090/api/routes/search?from=${from}&to=${to}`)
      .then((r) => r.json())
      .then((data) => setRoutes(data.schedules || []))
      .catch(() => setRoutes([]));
  }, [from, to]);

  return (
    <div style={{ fontFamily: "sans-serif", padding: 24 }}>
      <h2>RoutePulse React Search</h2>
      <input value={from} onChange={(e) => setFrom(e.target.value)} />
      {" → "}
      <input value={to} onChange={(e) => setTo(e.target.value)} />
      <ul>
        {routes.map((s) => (
          <li key={s.id}>{s.departureTime} - ₹{s.baseFare}</li>
        ))}
      </ul>
    </div>
  );
}
