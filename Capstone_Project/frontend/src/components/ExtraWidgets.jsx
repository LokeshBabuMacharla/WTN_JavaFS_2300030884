import React, { useState } from "react";
import { Leaf, ShieldCheck, Bus, Gift, CheckCircle2, MapPin, Clock, Sparkles, X } from "lucide-react";
import { SRTC_PARTNERS, PRIVATE_TRAVELS, MOST_SEARCHED_ROUTES } from "../data/mockData";

export function JourneyTimeline() {
  const steps = [
    { num: "01", title: "Search & Filter", desc: "Compare AC Sleeper, Volvo, & SRTC buses with live timings." },
    { num: "02", title: "Pick Smart Seats", desc: "Choose Lower/Upper deck berths or Ladies-Only safe seats." },
    { num: "03", title: "Instant Checkout", desc: "Pay securely via UPI, Card, NetBanking, Wallet, or Pay Later." },
    { num: "04", title: "Board & Track Live", desc: "Download e-ticket PNR & track your bus via GPS." },
  ];
  return (
    <section className="max-w-7xl mx-auto px-4 py-12">
      <h2 className="text-2xl font-extrabold text-[#0F2147] mb-2">How Your Journey Flows</h2>
      <p className="text-sm text-slate-500 mb-6">End-to-end reservation powered by RoutePulse microservices.</p>
      <div className="grid sm:grid-cols-2 lg:grid-cols-4 gap-4">
        {steps.map((s) => (
          <div key={s.num} className="bg-white rounded-2xl p-5 border border-slate-200 shadow-sm hover:shadow-md transition">
            <span className="inline-block text-xs font-extrabold text-red-600 bg-red-50 px-2.5 py-1 rounded-full mb-3">STEP {s.num}</span>
            <h3 className="font-bold text-[#0F2147] mb-1">{s.title}</h3>
            <p className="text-xs text-slate-500 leading-relaxed">{s.desc}</p>
          </div>
        ))}
      </div>
    </section>
  );
}

export function GreenInitiativesBanner() {
  return (
    <section className="max-w-7xl mx-auto px-4 py-4">
      <div className="rounded-3xl bg-gradient-to-r from-emerald-800 via-emerald-700 to-teal-700 text-white p-6 md:p-8 flex flex-col md:flex-row items-center justify-between gap-6 shadow-lg">
        <div className="flex items-start gap-4">
          <div className="w-14 h-14 rounded-2xl bg-white/15 flex items-center justify-center shrink-0">
            <Leaf className="w-7 h-7 text-emerald-200" />
          </div>
          <div>
            <span className="text-[11px] font-bold uppercase tracking-wider text-emerald-200">Green Initiatives</span>
            <h3 className="text-xl font-extrabold mt-0.5">Travel Greener with Pulse EV & Carbon Offset</h3>
            <p className="text-sm text-emerald-100 mt-1 max-w-xl">Choose electric intercity coaches or add a ₹10 carbon-offset credit at checkout. Every trip helps plant native trees along AP & Telangana highways.</p>
          </div>
        </div>
        <div className="flex gap-6 text-center shrink-0">
          <div><p className="text-2xl font-extrabold">42T+</p><p className="text-[11px] text-emerald-200">CO₂ Offset</p></div>
          <div><p className="text-2xl font-extrabold">1,800+</p><p className="text-[11px] text-emerald-200">Trees Planted</p></div>
        </div>
      </div>
    </section>
  );
}

export function PartnersAndRoutes({ onSelectRoute }) {
  const [modal, setModal] = useState(null); // "rental" | "refer"
  const [rentalSent, setRentalSent] = useState(false);

  return (
    <section className="max-w-7xl mx-auto px-4 py-10 space-y-10">
      <div>
        <div className="flex items-center justify-between mb-4">
          <h2 className="text-xl font-extrabold text-[#0F2147]">Government SRTC Partners</h2>
          <span className="inline-flex items-center gap-1 text-xs font-bold text-emerald-700 bg-emerald-50 px-3 py-1 rounded-full">
            <ShieldCheck className="w-3.5 h-3.5" /> Pulse Assured Verified
          </span>
        </div>
        <div className="grid sm:grid-cols-2 lg:grid-cols-4 gap-4">
          {SRTC_PARTNERS.map((s) => (
            <div key={s.name} className={`rounded-2xl p-5 text-white bg-gradient-to-br ${s.color} shadow`}>
              <p className="text-lg font-extrabold">{s.name}</p>
              <p className="text-xs text-white/80 mt-0.5">{s.full}</p>
              <p className="text-[11px] font-semibold mt-4 bg-white/15 inline-block px-2.5 py-1 rounded-full">{s.buses}</p>
            </div>
          ))}
        </div>
      </div>

      <div className="grid lg:grid-cols-3 gap-4">
        <div className="lg:col-span-2 bg-white rounded-2xl p-6 border border-slate-200">
          <h3 className="font-extrabold text-[#0F2147] mb-4">Top Private Travels</h3>
          <div className="grid sm:grid-cols-2 gap-3">
            {PRIVATE_TRAVELS.map((p) => (
              <div key={p.name} className="flex items-center justify-between p-3 rounded-xl border border-slate-100 bg-slate-50">
                <div>
                  <p className="font-bold text-sm text-[#0F2147]">{p.name}</p>
                  <p className="text-xs text-slate-500">{p.routes}</p>
                </div>
                <span className="text-xs font-bold bg-emerald-600 text-white px-2 py-1 rounded-lg">★ {p.rating}</span>
              </div>
            ))}
          </div>
        </div>

        <div className="space-y-3">
          <div className="bg-[#0F2147] text-white rounded-2xl p-5">
            <div className="flex items-center gap-2 mb-1"><Bus className="w-5 h-5 text-red-400" /><h4 className="font-bold">Bus Rentals & Charters</h4></div>
            <p className="text-xs text-slate-300 mb-3">Book group Volvo coaches for weddings, college trips & corporate tours.</p>
            <button onClick={() => { setRentalSent(false); setModal("rental"); }} className="text-xs font-bold bg-red-600 hover:bg-red-700 px-4 py-2 rounded-xl">Get Instant Quote</button>
          </div>
          <div className="bg-gradient-to-r from-amber-50 to-orange-50 border border-amber-200 rounded-2xl p-5">
            <div className="flex items-center gap-2 mb-1"><Gift className="w-5 h-5 text-amber-600" /><h4 className="font-bold text-[#0F2147]">Refer & Earn ₹150</h4></div>
            <p className="text-xs text-slate-600 mb-3">Share your RoutePulse code with friends and earn wallet credits.</p>
            <button onClick={() => setModal("refer")} className="text-xs font-bold bg-amber-600 hover:bg-amber-700 text-white px-4 py-2 rounded-xl">View Referral Code</button>
          </div>
        </div>
      </div>

      <div className="bg-white rounded-2xl p-6 border border-slate-200">
        <h3 className="font-extrabold text-[#0F2147] mb-4">Most Searched Routes</h3>
        <div className="grid sm:grid-cols-2 lg:grid-cols-3 gap-3">
          {MOST_SEARCHED_ROUTES.map((r) => (
            <button
              key={`${r.from}-${r.to}`}
              onClick={() => onSelectRoute(r.from, r.to)}
              className="flex items-center justify-between p-3.5 rounded-xl border border-slate-200 hover:border-red-400 hover:bg-red-50/40 transition text-left"
            >
              <div>
                <p className="font-bold text-sm text-[#0F2147]">{r.from} → {r.to}</p>
                <p className="text-xs text-slate-500">AC Sleeper & Semi-Sleeper</p>
              </div>
              <span className="text-xs font-extrabold text-red-600">from {r.price}</span>
            </button>
          ))}
        </div>
      </div>

      {modal === "rental" && (
        <div className="fixed inset-0 z-50 bg-black/50 flex items-center justify-center p-4">
          <div className="bg-white rounded-2xl max-w-md w-full p-6 relative shadow-xl">
            <button onClick={() => setModal(null)} className="absolute right-4 top-4 text-slate-400 hover:text-slate-700"><X className="w-5 h-5" /></button>
            <h3 className="text-lg font-extrabold text-[#0F2147] mb-3">Request Bus Rental Quote</h3>
            {rentalSent ? (
              <div className="text-center py-6">
                <CheckCircle2 className="w-12 h-12 text-emerald-600 mx-auto mb-2" />
                <p className="font-bold text-[#0F2147]">Quote Request Received!</p>
                <p className="text-xs text-slate-500 mt-1">Our fleet team will call you within 15 minutes.</p>
              </div>
            ) : (
              <form onSubmit={(e) => { e.preventDefault(); setRentalSent(true); }} className="space-y-3">
                <input required placeholder="Your Name" className="w-full border rounded-xl px-3 py-2 text-sm" />
                <input required placeholder="Phone Number" className="w-full border rounded-xl px-3 py-2 text-sm" />
                <input required placeholder="Pickup & Drop City" className="w-full border rounded-xl px-3 py-2 text-sm" />
                <select className="w-full border rounded-xl px-3 py-2 text-sm">
                  <option>36-Seater AC Volvo Coach</option>
                  <option>20-Seater Force Traveller</option>
                  <option>45-Seater Luxury Bus</option>
                </select>
                <button className="w-full bg-red-600 hover:bg-red-700 text-white font-bold py-2.5 rounded-xl text-sm">Submit Request</button>
              </form>
            )}
          </div>
        </div>
      )}

      {modal === "refer" && (
        <div className="fixed inset-0 z-50 bg-black/50 flex items-center justify-center p-4">
          <div className="bg-white rounded-2xl max-w-sm w-full p-6 relative text-center shadow-xl">
            <button onClick={() => setModal(null)} className="absolute right-4 top-4 text-slate-400 hover:text-slate-700"><X className="w-5 h-5" /></button>
            <Sparkles className="w-10 h-10 text-amber-500 mx-auto mb-2" />
            <h3 className="text-lg font-extrabold text-[#0F2147]">Refer & Earn ₹150</h3>
            <p className="text-xs text-slate-500 mt-1 mb-4">Share this code with your friends for instant cashback.</p>
            <div className="border-2 border-dashed border-amber-400 bg-amber-50 rounded-xl py-3 font-extrabold text-xl tracking-widest text-amber-700">PULSE150</div>
          </div>
        </div>
      )}
    </section>
  );
}
