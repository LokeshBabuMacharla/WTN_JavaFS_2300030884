import React, { useEffect, useState } from "react";

export default function App() {
  const [students, setStudents] = useState([]);
  const [query, setQuery] = useState("");
  const [status, setStatus] = useState("Checking API...");

  useEffect(() => {
    fetch("http://localhost:8095/api/students")
      .then((r) => (r.ok ? r.json() : Promise.reject()))
      .then((data) => {
        setStudents(Array.isArray(data) ? data : data.content || []);
        setStatus("API Online (8095)");
      })
      .catch(() => {
        setStudents([]);
        setStatus("API Offline");
      });
  }, []);

  const filtered = students.filter((s) =>
    `${s.name || ""} ${s.rollNumber || ""} ${s.department || ""}`
      .toLowerCase()
      .includes(query.toLowerCase())
  );

  return (
    <div style={{ fontFamily: "sans-serif", padding: 24 }}>
      <h2>Student Management System - React Search</h2>
      <p><strong>Status:</strong> {status}</p>
      <input
        value={query}
        onChange={(e) => setQuery(e.target.value)}
        placeholder="Search by name, roll number, or department"
      />
      <ul>
        {filtered.map((s, idx) => (
          <li key={s.id || idx}>
            {s.rollNumber || "N/A"} - {s.name || "Unnamed"} ({s.department || "General"})
          </li>
        ))}
      </ul>
    </div>
  );
}