import React, { useState, useEffect } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";
import { Clock, Star, Wifi, Zap, Filter, AlertCircle } from "lucide-react";
import { api } from "../services/api";
import { FALLBACK_SCHEDULES } from "../data/mockData";
import SeatModal from "../components/SeatModal";

export default function SearchPage() {
  const [params] = useSearchParams();
  const navigate = useNavigate();
  const from = params.get("from") || "Vijayawada";
  const to = params.get("to") || "Hyderabad";
  const date = params.get("date") || "2026-12-30";

  const [buses, setBuses] = useState([]);
  const [loading, setLoading] = useState(true);
  const [offlineNote, setOfflineNote] = useState(false);
  const [acOnly, setAcOnly] = useState(false);
  const [selectedBus, setSelectedBus] = useState(null);

  useEffect(() => {
    setLoading(true);
    api.searchSchedules(from, to)
      .then((data) => {
        setBuses(Array.isArray(data) ? data : []);
        setOfflineNote(false);
      })
      .catch(() => {
        setBuses(FALLBACK_SCHEDULES.filter((b) =>
          b.sourceCity.toLowerCase() === from.toLowerCase() &&
          b.destinationCity.toLowerCase() === to.toLowerCase()
        ).length ? FALLBACK_SCHEDULES.filter((b) =>
          b.sourceCity.toLowerCase() === from.toLowerCase() &&
          b.destinationCity.toLowerCase() === to.toLowerCase()
        ) : FALLBACK_SCHEDULES);
        setOfflineNote(true);
      })
      .finally(() => setLoading(false));
  }, [from, to]);

  const filtered = buses.filter((b) => !acOnly || (b.busType || "").toLowerCase().includes("ac"));

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <div className="bg-[#0F2147] text-white rounded-2xl p-5 flex flex-col sm:flex-row sm:items-center justify-between gap-3 mb-6">
        <div>
          <h1 className="text-xl font-extrabold">{from} → {to}</h1>
          <p className="text-xs text-slate-300">Journey Date: {date} · {filtered.length} buses available</p>
        </div>
        <div className="flex items-center gap-3">
          <label className="inline-flex items-center gap-2 text-xs font-semibold bg-white/10 px-3 py-2 rounded-xl cursor-pointer">
            <Filter className="w-3.5 h-3.5" />
            <input type="checkbox" checked={acOnly} onChange={(e) => setAcOnly(e.target.checked)} />
            AC Buses Only
          </label>
        </div>
      </div>

      {offlineNote && (
        <div className="mb-5 bg-amber-50 border border-amber-200 text-amber-800 rounded-xl px-4 py-3 text-xs flex items-center gap-2">
          <AlertCircle className="w-4 h-4 shrink-0" />
          Backend gateway (<code>localhost:8090</code>) is offline — showing sample schedules. Start Spring Boot microservices for live MySQL results.
        </div>
      )}

      {loading ? (
        <div className="text-center py-16 text-slate-500 text-sm">Loading schedules from route-service...</div>
      ) : (
        <div className="space-y-4">
          {filtered.map((bus) => (
            <div key={bus.id} className="bg-white rounded-2xl p-5 border border-slate-200 shadow-sm hover:shadow-md transition flex flex-col md:flex-row md:items-center justify-between gap-4">
              <div>
                <div className="flex items-center gap-2">
                  <h3 className="font-extrabold text-lg text-[#0F2147]">{bus.operatorName}</h3>
                  <span className="inline-flex items-center gap-0.5 text-xs font-bold bg-emerald-600 text-white px-2 py-0.5 rounded-lg">
                    <Star className="w-3 h-3 fill-current" /> {bus.rating || 4.5}
                  </span>
                </div>
                <p className="text-xs text-slate-500 mt-0.5">{bus.busType} · {bus.busNumber}</p>
                <div className="flex flex-wrap gap-2 mt-2 text-[11px] text-slate-600">
                  <span className="inline-flex items-center gap-1 bg-slate-100 px-2 py-0.5 rounded"><Wifi className="w-3 h-3" /> WiFi</span>
                  <span className="inline-flex items-center gap-1 bg-slate-100 px-2 py-0.5 rounded"><Zap className="w-3 h-3" /> Charging</span>
                  <span className="inline-flex items-center gap-1 bg-slate-100 px-2 py-0.5 rounded"><Clock className="w-3 h-3" /> Live GPS</span>
                </div>
              </div>

              <div className="flex items-center gap-6 text-center">
                <div>
                  <p className="text-lg font-extrabold text-[#0F2147]">{bus.departureTime}</p>
                  <p className="text-[11px] text-slate-500">{bus.sourceCity}</p>
                </div>
                <div className="text-xs text-slate-400 font-semibold">{bus.duration}</div>
                <div>
                  <p className="text-lg font-extrabold text-[#0F2147]">{bus.arrivalTime}</p>
                  <p className="text-[11px] text-slate-500">{bus.destinationCity}</p>
                </div>
              </div>

              <div className="flex md:flex-col items-center md:items-end justify-between gap-2">
                <p className="text-2xl font-extrabold text-[#0F2147]">₹{bus.fare}</p>
                <button
                  onClick={() => setSelectedBus(bus)}
                  className="bg-red-600 hover:bg-red-700 text-white font-bold text-sm px-5 py-2.5 rounded-xl transition"
                >
                  Select Seats
                </button>
              </div>
            </div>
          ))}
        </div>
      )}

      {selectedBus && (
        <SeatModal
          bus={selectedBus}
          date={date}
          onClose={() => setSelectedBus(null)}
          onProceed={(bookingDraft) => {
            sessionStorage.setItem("rp_checkout", JSON.stringify(bookingDraft));
            navigate("/checkout");
          }}
        />
      )}
    </div>
  );
}
