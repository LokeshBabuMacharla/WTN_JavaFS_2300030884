import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { CheckCircle2, Download, ShieldCheck, Smartphone, CreditCard, Building2, Wallet } from "lucide-react";
import { api } from "../services/api";
import { useAuth } from "../context/AuthContext";
import { downloadTicketPdf } from "../utils/pdfTicket";

export default function CheckoutPage() {
  const navigate = useNavigate();
  const { user } = useAuth();
  const draft = JSON.parse(sessionStorage.getItem("rp_checkout") || "null");

  const [name, setName] = useState(user?.fullName || "Lokesh Babu");
  const [email, setEmail] = useState(user?.email || "lokesh@klu.in");
  const [phone, setPhone] = useState(user?.phone || "9123456789");
  const [promo, setPromo] = useState("");
  const [discount, setDiscount] = useState(0);
  const [method, setMethod] = useState("UPI");
  const [upiApp, setUpiApp] = useState("PhonePe");
  const [processing, setProcessing] = useState(false);
  const [confirmed, setConfirmed] = useState(null);

  if (!draft) {
    return (
      <div className="max-w-xl mx-auto px-4 py-20 text-center">
        <p className="text-slate-600 mb-4">No active seat selection found.</p>
        <button onClick={() => navigate("/")} className="bg-red-600 text-white font-bold px-5 py-2.5 rounded-xl">Search Buses</button>
      </div>
    );
  }

  const total = Math.max(0, draft.baseFare - discount);

  const applyPromo = () => {
    if (promo.trim().toUpperCase() === "PULSE150") setDiscount(150);
    else if (promo.trim().toUpperCase() === "UPIBACK50") setDiscount(50);
    else setDiscount(0);
  };

  const handlePay = async (e) => {
    e.preventDefault();
    setProcessing(true);
    const payload = {
      scheduleId: draft.bus.id,
      operatorName: draft.bus.operatorName,
      sourceCity: draft.bus.sourceCity,
      destinationCity: draft.bus.destinationCity,
      travelDate: draft.date,
      departureTime: draft.bus.departureTime,
      boardingPoint: draft.boarding,
      droppingPoint: draft.dropping,
      seats: draft.seats.join(","),
      passengerName: name,
      passengerEmail: email,
      passengerPhone: phone,
      totalAmount: total,
      paymentMethod: method === "UPI" ? `UPI (${upiApp})` : method,
    };

    try {
      const booking = await api.createBooking(payload);
      await api.processPayment({ pnr: booking.pnr, method: payload.paymentMethod, amount: total });
      setConfirmed(booking);
    } catch {
      // Offline fallback confirmation so demo still works
      const mockBooking = { ...payload, pnr: "RP" + Math.floor(100000 + Math.random() * 900000), status: "CONFIRMED", offline: true };
      const saved = JSON.parse(localStorage.getItem("rp_local_bookings") || "[]");
      localStorage.setItem("rp_local_bookings", JSON.stringify([mockBooking, ...saved]));
      setConfirmed(mockBooking);
    } finally {
      setProcessing(false);
    }
  };

  const downloadTicket = () => {
    const content = `ROUTEPULSE E-TICKET\nPNR: ${confirmed.pnr}\nPassenger: ${confirmed.passengerName}\nRoute: ${confirmed.sourceCity} -> ${confirmed.destinationCity}\nDate: ${confirmed.travelDate} ${confirmed.departureTime}\nSeats: ${confirmed.seats}\nBoarding: ${confirmed.boardingPoint}\nDropping: ${confirmed.droppingPoint}\nTotal Paid: INR ${confirmed.totalAmount}\nStatus: ${confirmed.status}\n`;
    const blob = new Blob([content], { type: "text/plain" });
    const a = document.createElement("a");
    a.href = URL.createObjectURL(blob);
    a.download = `RoutePulse_${confirmed.pnr}.txt`;
    a.click();
  };

  if (confirmed) {
    return (
      <div className="max-w-xl mx-auto px-4 py-12">
        <div className="bg-white rounded-3xl p-8 border border-emerald-200 shadow-xl text-center">
          <CheckCircle2 className="w-16 h-16 text-emerald-600 mx-auto mb-3" />
          <h2 className="text-2xl font-extrabold text-[#0F2147]">Booking Confirmed!</h2>
          <p className="text-sm text-slate-500 mt-1">PNR: <strong className="text-emerald-700 font-mono">{confirmed.pnr}</strong></p>
          {confirmed.offline && (
            <p className="text-[11px] bg-amber-50 text-amber-800 rounded-lg px-3 py-1.5 mt-3">Saved locally (start API Gateway on port 8090 to persist in MySQL & trigger Kafka event).</p>
          )}
          <div className="text-left bg-slate-50 rounded-2xl p-4 mt-5 space-y-1.5 text-sm">
            <p><strong>Route:</strong> {confirmed.sourceCity} → {confirmed.destinationCity}</p>
            <p><strong>Operator:</strong> {confirmed.operatorName}</p>
            <p><strong>Seats:</strong> {confirmed.seats}</p>
            <p><strong>Date & Time:</strong> {confirmed.travelDate} at {confirmed.departureTime}</p>
            <p><strong>Boarding:</strong> {confirmed.boardingPoint}</p>
            <p><strong>Amount Paid:</strong> ₹{confirmed.totalAmount}</p>
          </div>
          <div className="flex flex-wrap justify-center gap-3 mt-6">
            <button onClick={downloadTicket} className="inline-flex items-center gap-2 bg-[#0F2147] text-white font-bold px-5 py-2.5 rounded-xl text-sm">
              <Download className="w-4 h-4" /> Download PDF E-Ticket
            </button>
            <button onClick={() => navigate("/trips")} className="bg-red-600 text-white font-bold px-5 py-2.5 rounded-xl text-sm">View My Trips</button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="max-w-5xl mx-auto px-4 py-8 grid md:grid-cols-3 gap-6">
      <form onSubmit={handlePay} className="md:col-span-2 bg-white rounded-2xl p-6 border border-slate-200 space-y-5">
        <h2 className="text-xl font-extrabold text-[#0F2147]">Passenger Details</h2>
        <div className="grid sm:grid-cols-2 gap-4">
          <input required value={name} onChange={(e) => setName(e.target.value)} placeholder="Full Name" className="border rounded-xl px-3 py-2.5 text-sm" />
          <input required value={phone} onChange={(e) => setPhone(e.target.value)} placeholder="Phone Number" className="border rounded-xl px-3 py-2.5 text-sm" />
          <input required type="email" value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email Address" className="border rounded-xl px-3 py-2.5 text-sm sm:col-span-2" />
        </div>

        <h3 className="text-lg font-extrabold text-[#0F2147] pt-2">Payment Method</h3>
        <div className="grid grid-cols-2 sm:grid-cols-4 gap-2">
          {[
            { id: "UPI", label: "UPI", icon: Smartphone },
            { id: "CARD", label: "Card", icon: CreditCard },
            { id: "NETBANKING", label: "NetBank", icon: Building2 },
            { id: "WALLET", label: "Wallet", icon: Wallet },
          ].map(({ id, label, icon: Icon }) => (
            <button
              type="button"
              key={id}
              onClick={() => setMethod(id)}
              className={`flex flex-col items-center gap-1 p-3 rounded-xl border text-xs font-bold transition ${
                method === id ? "border-red-600 bg-red-50 text-red-600" : "border-slate-200 text-slate-600"
              }`}
            >
              <Icon className="w-4 h-4" /> {label}
            </button>
          ))}
        </div>

        {method === "UPI" && (
          <div className="flex flex-wrap gap-2">
            {["GPay", "PhonePe", "Paytm", "BHIM"].map((app) => (
              <button
                type="button"
                key={app}
                onClick={() => setUpiApp(app)}
                className={`px-3 py-1.5 rounded-lg text-xs font-bold border ${
                  upiApp === app ? "bg-[#0F2147] text-white border-[#0F2147]" : "bg-slate-50 text-slate-700"
                }`}
              >
                {app}
              </button>
            ))}
          </div>
        )}

        <button disabled={processing} className="w-full bg-red-600 hover:bg-red-700 text-white font-bold py-3 rounded-xl text-sm shadow-lg transition">
          {processing ? "Processing via Payment Service..." : `Pay ₹${total} & Confirm Ticket`}
        </button>
        <p className="text-[11px] text-slate-500 flex items-center gap-1 justify-center"><ShieldCheck className="w-3.5 h-3.5 text-emerald-600" /> Secured with Spring Security + JWT</p>
      </form>

      <div className="bg-white rounded-2xl p-6 border border-slate-200 h-fit space-y-4">
        <h3 className="font-extrabold text-[#0F2147]">Fare Summary</h3>
        <div className="text-sm space-y-1.5">
          <p className="font-bold">{draft.bus.operatorName}</p>
          <p className="text-xs text-slate-500">{draft.bus.sourceCity} → {draft.bus.destinationCity}</p>
          <p className="text-xs text-slate-500">Seats: {draft.seats.join(", ")}</p>
          <div className="flex justify-between pt-2 border-t"><span>Base Fare</span><strong>₹{draft.baseFare}</strong></div>
          <div className="flex justify-between text-emerald-600"><span>Promo Discount</span><strong>-₹{discount}</strong></div>
          <div className="flex justify-between text-lg font-extrabold text-[#0F2147] pt-2 border-t"><span>Total</span><span>₹{total}</span></div>
        </div>
        <div className="flex gap-2">
          <input value={promo} onChange={(e) => setPromo(e.target.value)} placeholder="PULSE150" className="flex-1 border rounded-lg px-2.5 py-1.5 text-xs uppercase" />
          <button type="button" onClick={applyPromo} className="bg-[#0F2147] text-white text-xs font-bold px-3 rounded-lg">Apply</button>
        </div>
      </div>
    </div>
  );
}
