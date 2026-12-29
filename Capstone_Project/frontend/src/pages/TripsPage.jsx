import React, { useState, useEffect } from "react";
import { Ticket, XCircle, MapPin, Download } from "lucide-react";
import { downloadTicketPdf } from "../utils/pdfTicket";
import { api } from "../services/api";
import { useAuth } from "../context/AuthContext";

export default function TripsPage() {
  const { user } = useAuth();
  const [bookings, setBookings] = useState([]);
  const [gps, setGps] = useState(null);

  const load = () => {
    const email = user?.email || "lokesh@klu.in";
    api.getBookingsByEmail(email)
      .then((data) => setBookings(Array.isArray(data) ? data : []))
      .catch(() => {
        setBookings(JSON.parse(localStorage.getItem("rp_local_bookings") || "[]"));
      });
  };

  useEffect(() => { load(); }, [user]);

  const cancel = async (pnr) => {
    try {
      await api.cancelBooking(pnr);
      await api.refundPayment(pnr).catch(() => {});
      load();
    } catch {
      const updated = bookings.map((b) =>
        b.pnr === pnr ? { ...b, status: "CANCELLED", refundAmount: Math.round(b.totalAmount * 0.85) } : b
      );
      localStorage.setItem("rp_local_bookings", JSON.stringify(updated));
      setBookings(updated);
    }
  };

  return (
    <div className="max-w-5xl mx-auto px-4 py-8">
      <h1 className="text-2xl font-extrabold text-[#0F2147] mb-6 flex items-center gap-2"><Ticket className="w-6 h-6 text-red-600" /> My Trips & Booking History</h1>
      {bookings.length === 0 ? (
        <div className="bg-white rounded-2xl p-10 border text-center text-slate-500 text-sm">No bookings yet. Search and book a bus to see your PNR here.</div>
      ) : (
        <div className="space-y-4">
          {bookings.map((b) => (
            <div key={b.pnr} className="bg-white rounded-2xl p-5 border border-slate-200 flex flex-col sm:flex-row sm:items-center justify-between gap-4">
              <div>
                <div className="flex items-center gap-2">
                  <span className="font-mono font-extrabold text-sm text-[#0F2147]">{b.pnr}</span>
                  <span className={`text-[10px] font-bold px-2 py-0.5 rounded-full ${b.status === "CONFIRMED" ? "bg-emerald-50 text-emerald-700" : "bg-red-50 text-red-600"}`}>{b.status}</span>
                </div>
                <p className="font-bold text-[#0F2147] mt-1">{b.sourceCity} → {b.destinationCity} ({b.operatorName})</p>
                <p className="text-xs text-slate-500">{b.travelDate} {b.departureTime} · Seats: {b.seats} · ₹{b.totalAmount}</p>
                {b.status === "CANCELLED" && <p className="text-xs text-emerald-700 font-semibold mt-1">Refund Initiated: ₹{b.refundAmount}</p>}
              </div>
              {b.status === "CONFIRMED" && (
                <div className="flex gap-2">
                  <button onClick={() => downloadTicketPdf(b)} className="inline-flex items-center gap-1 text-xs font-bold bg-[#0F2147] text-white hover:bg-slate-800 px-3 py-2 rounded-xl"><Download className="w-3.5 h-3.5" /> PDF</button>
                  <button onClick={() => setGps(b)} className="inline-flex items-center gap-1 text-xs font-bold bg-slate-100 hover:bg-slate-200 px-3 py-2 rounded-xl"><MapPin className="w-3.5 h-3.5 text-emerald-600" /> Track Live</button>
                  <button onClick={() => cancel(b.pnr)} className="inline-flex items-center gap-1 text-xs font-bold bg-red-50 hover:bg-red-100 text-red-600 px-3 py-2 rounded-xl"><XCircle className="w-3.5 h-3.5" /> Cancel (85% Refund)</button>
                </div>
              )}
            </div>
          ))}
        </div>
      )}

      {gps && (
        <div className="fixed inset-0 z-50 bg-black/50 flex items-center justify-center p-4">
          <div className="bg-white rounded-2xl max-w-md w-full p-6">
            <h3 className="font-extrabold text-[#0F2147] mb-1">Live GPS Tracker — {gps.operatorName}</h3>
            <p className="text-xs text-slate-500 mb-4">{gps.sourceCity} → {gps.destinationCity} (PNR: {gps.pnr})</p>
            <div className="bg-emerald-50 border border-emerald-200 rounded-xl p-4 text-xs space-y-1">
              <p className="font-bold text-emerald-800">● On Time — Approaching NH65 Highway Toll</p>
              <p className="text-emerald-700">Speed: 74 km/h · ETA next stop: 28 mins</p>
            </div>
            <button onClick={() => setGps(null)} className="mt-4 w-full bg-[#0F2147] text-white font-bold py-2 rounded-xl text-sm">Close</button>
          </div>
        </div>
      )}
    </div>
  );
}
