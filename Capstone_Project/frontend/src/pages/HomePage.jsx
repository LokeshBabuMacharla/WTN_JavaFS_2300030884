import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Search, Calendar, ArrowLeftRight, ShieldCheck, Clock, Sparkles } from "lucide-react";
import { CITIES, OFFERS } from "../data/mockData";
import { JourneyTimeline, GreenInitiativesBanner, PartnersAndRoutes } from "../components/ExtraWidgets";

export default function HomePage() {
  const navigate = useNavigate();
  const [from, setFrom] = useState("Vijayawada");
  const [to, setTo] = useState("Hyderabad");
  const [date, setDate] = useState("2026-12-30");

  const handleSearch = (e) => {
    e.preventDefault();
    navigate(`/search?from=${encodeURIComponent(from)}&to=${encodeURIComponent(to)}&date=${encodeURIComponent(date)}`);
  };

  return (
    <div>
      <section className="relative bg-[#0F2147] text-white overflow-hidden">
        <img src="/images/hero-bus.jpg" alt="RoutePulse Luxury Bus" className="absolute inset-0 w-full h-full object-cover opacity-30" />
        <div className="relative max-w-7xl mx-auto px-4 py-16 md:py-24">
          <div className="inline-flex items-center gap-1.5 bg-white/10 backdrop-blur border border-white/20 px-3 py-1 rounded-full text-xs font-semibold mb-4">
            <Sparkles className="w-3.5 h-3.5 text-amber-300" /> India's Smart Intercity Bus Platform
          </div>
          <h1 className="text-3xl md:text-5xl font-extrabold max-w-2xl leading-tight">
            Book Verified AC Sleepers & <span className="text-red-400">Live-Tracked</span> Buses
          </h1>
          <p className="text-slate-200 mt-3 max-w-xl text-sm md:text-base">
            Instant e-tickets, safe Ladies-Only seats, and full Spring Boot microservices integration with JWT security.
          </p>

          <form onSubmit={handleSearch} className="mt-8 bg-white text-slate-900 rounded-2xl p-4 shadow-2xl grid md:grid-cols-4 gap-3 items-end">
            <div>
              <label className="text-[11px] font-bold uppercase text-slate-500">From</label>
              <select value={from} onChange={(e) => setFrom(e.target.value)} className="w-full mt-1 border border-slate-200 rounded-xl px-3 py-2.5 text-sm font-semibold">
                {CITIES.map((c) => <option key={c}>{c}</option>)}
              </select>
            </div>
            <div className="relative">
              <button
                type="button"
                onClick={() => { setFrom(to); setTo(from); }}
                className="hidden md:flex absolute -left-5 bottom-2.5 z-10 w-8 h-8 rounded-full bg-slate-100 border border-slate-300 items-center justify-center hover:bg-red-50 hover:text-red-600"
              >
                <ArrowLeftRight className="w-3.5 h-3.5" />
              </button>
              <label className="text-[11px] font-bold uppercase text-slate-500">To</label>
              <select value={to} onChange={(e) => setTo(e.target.value)} className="w-full mt-1 border border-slate-200 rounded-xl px-3 py-2.5 text-sm font-semibold">
                {CITIES.map((c) => <option key={c}>{c}</option>)}
              </select>
            </div>
            <div>
              <label className="text-[11px] font-bold uppercase text-slate-500 flex items-center gap-1"><Calendar className="w-3 h-3" /> Journey Date</label>
              <input type="date" value={date} onChange={(e) => setDate(e.target.value)} className="w-full mt-1 border border-slate-200 rounded-xl px-3 py-2.5 text-sm font-semibold" />
            </div>
            <button type="submit" className="bg-red-600 hover:bg-red-700 text-white font-bold py-2.5 rounded-xl flex items-center justify-center gap-2 transition shadow-lg shadow-red-600/30">
              <Search className="w-4 h-4" /> Search Buses
            </button>
          </form>

          <div className="flex flex-wrap gap-6 mt-6 text-xs font-semibold text-slate-200">
            <span className="flex items-center gap-1.5"><ShieldCheck className="w-4 h-4 text-emerald-400" /> Verified Operators</span>
            <span className="flex items-center gap-1.5"><Clock className="w-4 h-4 text-amber-300" /> Instant Refund on Cancel</span>
          </div>
        </div>
      </section>

      <section className="max-w-7xl mx-auto px-4 pt-10">
        <h2 className="text-xl font-extrabold text-[#0F2147] mb-4">Trending Offers</h2>
        <div className="grid sm:grid-cols-2 lg:grid-cols-4 gap-4">
          {OFFERS.map((o) => (
            <div key={o.code} className="bg-white rounded-2xl p-4 border border-slate-200 shadow-sm hover:border-red-300 transition">
              <span className="text-[10px] font-extrabold uppercase bg-red-50 text-red-600 px-2 py-0.5 rounded">{o.badge}</span>
              <h3 className="font-extrabold text-[#0F2147] mt-2">{o.title}</h3>
              <p className="text-xs text-slate-500 mt-0.5">{o.desc}</p>
              <div className="mt-3 text-xs font-mono font-bold bg-slate-100 inline-block px-2.5 py-1 rounded-lg">{o.code}</div>
            </div>
          ))}
        </div>
      </section>

      <JourneyTimeline />
      <GreenInitiativesBanner />
      <PartnersAndRoutes onSelectRoute={(f, t) => navigate(`/search?from=${f}&to=${t}&date=${date}`)} />
    </div>
  );
}
