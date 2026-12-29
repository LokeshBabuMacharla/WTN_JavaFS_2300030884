import React, { useState } from "react";

const TABS = {
  "Top Routes": ["Vijayawada to Hyderabad", "Hyderabad to Bengaluru", "Vijayawada to Visakhapatnam", "Hyderabad to Chennai", "Guntur to Hyderabad"],
  "Top Cities": ["Vijayawada", "Hyderabad", "Bengaluru", "Visakhapatnam", "Chennai", "Tirupati"],
  "Bus Operators": ["Orange Travels", "Morning Star Travels", "APSRTC Garuda Plus", "TGSRTC", "VRL Travels", "Kaveri Travels"],
  "Platform Info": ["Spring Boot Microservices", "JWT + RBAC Security", "Apache Kafka Events", "Swagger / OpenAPI Docs", "MySQL + Spring Data JPA"],
};

export default function Footer() {
  const [active, setActive] = useState("Top Routes");
  return (
    <footer className="bg-[#0F2147] text-slate-300 mt-16">
      <div className="max-w-7xl mx-auto px-4 py-10">
        <div className="flex flex-wrap gap-2 border-b border-white/10 pb-4 mb-5">
          {Object.keys(TABS).map((tab) => (
            <button
              key={tab}
              onClick={() => setActive(tab)}
              className={`text-xs font-bold px-3.5 py-1.5 rounded-full transition ${
                active === tab ? "bg-red-600 text-white" : "bg-white/10 text-slate-300 hover:bg-white/20"
              }`}
            >
              {tab}
            </button>
          ))}
        </div>
        <div className="flex flex-wrap gap-x-6 gap-y-2 text-xs text-slate-300 mb-8">
          {TABS[active].map((item) => (
            <span key={item} className="hover:text-white cursor-pointer">{item}</span>
          ))}
        </div>
        <div className="flex flex-col sm:flex-row items-center justify-between text-xs text-slate-400 border-t border-white/10 pt-5 gap-2">
          <p><strong className="text-white">RoutePulse</strong> — Online Bus Ticket Reservation System (KL University WTN Capstone)</p>
          <p>Roll No: 2300030884 · Macharla Lokesh Babu</p>
        </div>
      </div>
    </footer>
  );
}
