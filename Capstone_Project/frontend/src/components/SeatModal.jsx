import React, { useState, useEffect } from "react";
import { X, MapPin } from "lucide-react";
import { api } from "../services/api";

const LOWER_SEATS = ["L1", "L2", "L3", "L4", "L5", "L6", "L7", "L8", "L9", "L10", "L11", "L12"];
const UPPER_SEATS = ["U1", "U2", "U3", "U4", "U5", "U6", "U7", "U8", "U9", "U10", "U11", "U12"];
const LADIES_SEATS = ["L4", "L8", "U4"];

export default function SeatModal({ bus, date, onClose, onProceed }) {
  const [selected, setSelected] = useState([]);
  const [booked, setBooked] = useState(["L2", "L7", "U3"]);
  const boardingList = (bus.boardingPoints || "Benz Circle,PNBS").split(",").map((s) => s.trim());
  const droppingList = (bus.droppingPoints || "LB Nagar,Ameerpet,Gachibowli").split(",").map((s) => s.trim());
  const [boarding, setBoarding] = useState(boardingList[0]);
  const [dropping, setDropping] = useState(droppingList[0]);

  useEffect(() => {
    if (bus.id && date) {
      api.getBookedSeats(bus.id, date)
        .then((live) => {
          if (Array.isArray(live) && live.length > 0) setBooked(live);
        })
        .catch(() => {});
    }
  }, [bus.id, date]);

  const toggle = (seat) => {
    if (booked.includes(seat)) return;
    setSelected((prev) =>
      prev.includes(seat) ? prev.filter((s) => s !== seat) : prev.length < 6 ? [...prev, seat] : prev
    );
  };

  const renderDeck = (title, seats) => (
    <div className="bg-slate-50 rounded-2xl p-4 border border-slate-200">
      <p className="text-xs font-extrabold text-slate-600 mb-3 uppercase tracking-wide">{title}</p>
      <div className="grid grid-cols-4 gap-2">
        {seats.map((s) => {
          const isBooked = booked.includes(s);
          const isSel = selected.includes(s);
          const isLady = LADIES_SEATS.includes(s);
          return (
            <button
              key={s}
              onClick={() => toggle(s)}
              disabled={isBooked}
              className={`h-11 rounded-lg text-xs font-bold border transition ${
                isBooked
                  ? "bg-slate-200 text-slate-400 border-slate-300 cursor-not-allowed"
                  : isSel
                  ? "bg-emerald-600 text-white border-emerald-700 shadow"
                  : isLady
                  ? "bg-pink-50 text-pink-700 border-pink-300 hover:bg-pink-100"
                  : "bg-white text-[#0F2147] border-slate-300 hover:border-red-500"
              }`}
            >
              {s}
            </button>
          );
        })}
      </div>
    </div>
  );

  return (
    <div className="fixed inset-0 z-50 bg-black/50 flex items-center justify-center p-4">
      <div className="bg-white rounded-3xl max-w-3xl w-full p-6 max-h-[90vh] overflow-y-auto relative shadow-2xl">
        <button onClick={onClose} className="absolute right-5 top-5 text-slate-400 hover:text-slate-700"><X className="w-5 h-5" /></button>
        <h3 className="text-xl font-extrabold text-[#0F2147]">{bus.operatorName}</h3>
        <p className="text-xs text-slate-500 mb-4">{bus.busType} · {bus.sourceCity} → {bus.destinationCity} ({date})</p>

        <div className="flex flex-wrap gap-4 text-xs mb-4">
          <span className="flex items-center gap-1.5"><span className="w-3.5 h-3.5 rounded bg-white border border-slate-300 inline-block" /> Available</span>
          <span className="flex items-center gap-1.5"><span className="w-3.5 h-3.5 rounded bg-emerald-600 inline-block" /> Selected</span>
          <span className="flex items-center gap-1.5"><span className="w-3.5 h-3.5 rounded bg-pink-100 border border-pink-300 inline-block" /> Ladies-Only</span>
          <span className="flex items-center gap-1.5"><span className="w-3.5 h-3.5 rounded bg-slate-200 inline-block" /> Booked</span>
        </div>

        <div className="grid md:grid-cols-2 gap-4 mb-5">
          {renderDeck("Lower Deck", LOWER_SEATS)}
          {renderDeck("Upper Deck", UPPER_SEATS)}
        </div>

        <div className="grid sm:grid-cols-2 gap-4 mb-5">
          <div>
            <label className="text-xs font-bold text-slate-600 flex items-center gap-1 mb-1"><MapPin className="w-3.5 h-3.5 text-red-600" /> Boarding Point</label>
            <select value={boarding} onChange={(e) => setBoarding(e.target.value)} className="w-full border rounded-xl px-3 py-2 text-sm">
              {boardingList.map((b) => <option key={b}>{b}</option>)}
            </select>
          </div>
          <div>
            <label className="text-xs font-bold text-slate-600 flex items-center gap-1 mb-1"><MapPin className="w-3.5 h-3.5 text-emerald-600" /> Dropping Point</label>
            <select value={dropping} onChange={(e) => setDropping(e.target.value)} className="w-full border rounded-xl px-3 py-2 text-sm">
              {droppingList.map((d) => <option key={d}>{d}</option>)}
            </select>
          </div>
        </div>

        <div className="flex flex-col sm:flex-row items-center justify-between gap-3 pt-4 border-t">
          <div>
            <p className="text-xs text-slate-500">Selected Seats: <strong className="text-[#0F2147]">{selected.length ? selected.join(", ") : "None"}</strong></p>
            <p className="text-lg font-extrabold text-[#0F2147]">₹{selected.length * bus.fare}</p>
          </div>
          <button
            disabled={selected.length === 0}
            onClick={() => onProceed({ bus, date, seats: selected, boarding, dropping, baseFare: selected.length * bus.fare })}
            className="bg-red-600 disabled:bg-slate-300 hover:bg-red-700 text-white font-bold px-6 py-3 rounded-xl text-sm transition"
          >
            Continue to Checkout →
          </button>
        </div>
      </div>
    </div>
  );
}
