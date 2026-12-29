import React from "react";
export default function Welcome({ count }) {
  return (
    <div className="bg-gradient-to-r from-indigo-700 to-blue-700 text-white rounded-2xl p-6 mb-6 shadow-lg flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4">
      <div>
        <span className="text-[11px] font-bold uppercase tracking-wider text-indigo-200">Student Registration Microservice</span>
        <h1 className="text-2xl font-extrabold mt-0.5">Welcome to Student Management Portal</h1>
        <p className="text-sm text-indigo-100 mt-1">React.js (Vite) connected to Spring Boot, Eureka, API Gateway, Resilience4J, Kafka & MySQL.</p>
      </div>
      <div className="bg-white/15 rounded-xl px-5 py-3 text-center shrink-0">
        <p className="text-2xl font-extrabold">{count}</p>
        <p className="text-[11px] text-indigo-100">Active Students</p>
      </div>
    </div>
  );
}
