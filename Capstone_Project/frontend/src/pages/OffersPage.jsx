import React from "react";
import { Tag } from "lucide-react";
import { OFFERS } from "../data/mockData";

export default function OffersPage() {
  return (
    <div className="max-w-5xl mx-auto px-4 py-10">
      <h1 className="text-2xl font-extrabold text-[#0F2147] mb-6 flex items-center gap-2"><Tag className="w-6 h-6 text-red-600" /> Active Bus Booking Offers</h1>
      <div className="grid sm:grid-cols-2 gap-4">
        {OFFERS.map((o) => (
          <div key={o.code} className="bg-white rounded-2xl p-6 border border-slate-200 shadow-sm">
            <span className="text-[10px] font-extrabold bg-red-50 text-red-600 px-2.5 py-1 rounded-full">{o.badge}</span>
            <h3 className="text-xl font-extrabold text-[#0F2147] mt-3">{o.title}</h3>
            <p className="text-sm text-slate-500 mt-1">{o.desc}</p>
            <div className="mt-4 border-2 border-dashed border-slate-300 inline-block px-4 py-1.5 rounded-xl font-mono font-bold text-[#0F2147]">{o.code}</div>
          </div>
        ))}
      </div>
    </div>
  );
}
