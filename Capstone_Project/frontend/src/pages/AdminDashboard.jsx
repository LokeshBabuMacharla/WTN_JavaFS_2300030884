import React, { useState, useEffect } from "react";
import { ShieldCheck, Bus, Route as RouteIcon, Bell, Trash2, Plus, Pencil, AlertCircle, X } from "lucide-react";
import { api } from "../services/api";
import { useAuth } from "../context/AuthContext";

const EMPTY_OP = { name: "", contactPhone: "", contactEmail: "" };
const EMPTY_BUS = { busNumber: "", operatorName: "Orange Travels", busType: "AC Sleeper (2+1)", totalSeats: 36 };
const EMPTY_SCH = {
  sourceCity: "Vijayawada", destinationCity: "Hyderabad", operatorName: "Orange Travels",
  busNumber: "AP39TJ1122", busType: "AC Sleeper (2+1)", departureTime: "21:30", arrivalTime: "03:00",
  duration: "5h 30m", fare: 899, boardingPoints: "Benz Circle,PNBS", droppingPoints: "LB Nagar,Ameerpet"
};

export default function AdminDashboard() {
  const { user } = useAuth();
  const [tab, setTab] = useState("operators");
  const [operators, setOperators] = useState([]);
  const [buses, setBuses] = useState([]);
  const [schedules, setSchedules] = useState([]);
  const [bookings, setBookings] = useState([]);
  const [logs, setLogs] = useState([]);
  const [error, setError] = useState("");

  const [opForm, setOpForm] = useState(EMPTY_OP);
  const [editOpId, setEditOpId] = useState(null);

  const [busForm, setBusForm] = useState(EMPTY_BUS);
  const [editBusId, setEditBusId] = useState(null);

  const [schForm, setSchForm] = useState(EMPTY_SCH);
  const [editSchId, setEditSchId] = useState(null);

  const refresh = () => {
    setError("");
    Promise.all([
      api.getOperators().then(setOperators),
      api.getBuses().then(setBuses),
      api.getSchedules().then(setSchedules),
      api.getBookings().then(setBookings),
      api.getNotifications().then(setLogs),
    ]).catch((err) => setError(err.message || "Could not reach API Gateway at http://localhost:8090"));
  };

  useEffect(() => { refresh(); }, []);

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <div className="bg-[#0F2147] text-white rounded-2xl p-6 mb-6 flex flex-col sm:flex-row sm:items-center justify-between gap-3">
        <div>
          <span className="inline-flex items-center gap-1 text-[11px] font-bold uppercase text-emerald-300"><ShieldCheck className="w-4 h-4" /> Role-Protected Dashboard ({user?.role})</span>
          <h1 className="text-2xl font-extrabold mt-0.5">Admin & Operator Management</h1>
          <p className="text-xs text-slate-300">Full CRUD (Create, Read, Edit/Update, Delete) protected by API Gateway JWT & RBAC.</p>
        </div>
        <button onClick={refresh} className="bg-white/15 hover:bg-white/25 text-xs font-bold px-4 py-2 rounded-xl">Refresh Live Data</button>
      </div>

      {error && (
        <div className="mb-5 bg-amber-50 border border-amber-200 text-amber-800 rounded-xl px-4 py-3 text-xs flex items-center gap-2">
          <AlertCircle className="w-4 h-4 shrink-0" /> {error}
        </div>
      )}

      <div className="flex flex-wrap gap-2 mb-6">
        {[
          { id: "operators", label: `Operators (${operators.length})`, icon: ShieldCheck },
          { id: "buses", label: `Buses (${buses.length})`, icon: Bus },
          { id: "schedules", label: `Routes & Schedules (${schedules.length})`, icon: RouteIcon },
          { id: "bookings", label: `Bookings (${bookings.length})`, icon: Bell },
          { id: "logs", label: `Kafka Logs (${logs.length})`, icon: Bell },
        ].map(({ id, label, icon: Icon }) => (
          <button
            key={id}
            onClick={() => setTab(id)}
            className={`inline-flex items-center gap-1.5 text-xs font-bold px-4 py-2.5 rounded-xl border transition ${
              tab === id ? "bg-red-600 text-white border-red-600" : "bg-white text-slate-700 border-slate-200"
            }`}
          >
            <Icon className="w-3.5 h-3.5" /> {label}
          </button>
        ))}
      </div>

      {tab === "operators" && (
        <div className="grid lg:grid-cols-3 gap-6">
          <form onSubmit={async (e) => {
            e.preventDefault();
            try {
              if (editOpId) await api.updateOperator(editOpId, opForm);
              else await api.createOperator(opForm);
              setOpForm(EMPTY_OP); setEditOpId(null); refresh();
            } catch (err) { setError(err.message); }
          }} className="bg-white rounded-2xl p-5 border space-y-3 h-fit">
            <div className="flex items-center justify-between">
              <h3 className="font-bold text-[#0F2147] flex items-center gap-1.5">{editOpId ? <Pencil className="w-4 h-4 text-amber-600" /> : <Plus className="w-4 h-4 text-red-600" />} {editOpId ? "Edit Operator" : "Add Operator"}</h3>
              {editOpId && <button type="button" onClick={() => { setEditOpId(null); setOpForm(EMPTY_OP); }} className="text-slate-400 hover:text-slate-700"><X className="w-4 h-4" /></button>}
            </div>
            <input required value={opForm.name} onChange={(e) => setOpForm({ ...opForm, name: e.target.value })} placeholder="Operator Name" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <input required value={opForm.contactPhone} onChange={(e) => setOpForm({ ...opForm, contactPhone: e.target.value })} placeholder="Phone" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <input required type="email" value={opForm.contactEmail} onChange={(e) => setOpForm({ ...opForm, contactEmail: e.target.value })} placeholder="Email" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <button className="w-full bg-[#0F2147] text-white font-bold py-2 rounded-xl text-sm">{editOpId ? "Update Operator" : "Save Operator"}</button>
          </form>
          <div className="lg:col-span-2 bg-white rounded-2xl border overflow-x-auto">
            <table className="w-full text-sm">
              <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">Name</th><th className="p-3 text-left">Phone</th><th className="p-3 text-left">Email</th><th className="p-3 text-right">Actions</th></tr></thead>
              <tbody>
                {operators.map((o) => (
                  <tr key={o.id} className="border-t">
                    <td className="p-3 font-bold">{o.name}</td>
                    <td className="p-3">{o.contactPhone}</td>
                    <td className="p-3">{o.contactEmail}</td>
                    <td className="p-3 text-right space-x-2">
                      <button onClick={() => { setEditOpId(o.id); setOpForm({ name: o.name, contactPhone: o.contactPhone || "", contactEmail: o.contactEmail || "" }); }} className="text-amber-600 hover:text-amber-800" title="Edit"><Pencil className="w-4 h-4 inline" /></button>
                      <button onClick={async () => { await api.deleteOperator(o.id); refresh(); }} className="text-red-500 hover:text-red-700" title="Delete"><Trash2 className="w-4 h-4 inline" /></button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {tab === "buses" && (
        <div className="grid lg:grid-cols-3 gap-6">
          <form onSubmit={async (e) => {
            e.preventDefault();
            try {
              const payload = { ...busForm, totalSeats: Number(busForm.totalSeats) };
              if (editBusId) await api.updateBus(editBusId, payload);
              else await api.createBus(payload);
              setBusForm(EMPTY_BUS); setEditBusId(null); refresh();
            } catch (err) { setError(err.message); }
          }} className="bg-white rounded-2xl p-5 border space-y-3 h-fit">
            <div className="flex items-center justify-between">
              <h3 className="font-bold text-[#0F2147] flex items-center gap-1.5">{editBusId ? <Pencil className="w-4 h-4 text-amber-600" /> : <Plus className="w-4 h-4 text-red-600" />} {editBusId ? "Edit Bus" : "Add Bus"}</h3>
              {editBusId && <button type="button" onClick={() => { setEditBusId(null); setBusForm(EMPTY_BUS); }} className="text-slate-400 hover:text-slate-700"><X className="w-4 h-4" /></button>}
            </div>
            <input required value={busForm.busNumber} onChange={(e) => setBusForm({ ...busForm, busNumber: e.target.value })} placeholder="Bus Number (e.g. AP39XX1234)" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <input required value={busForm.operatorName} onChange={(e) => setBusForm({ ...busForm, operatorName: e.target.value })} placeholder="Operator Name" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <input required value={busForm.busType} onChange={(e) => setBusForm({ ...busForm, busType: e.target.value })} placeholder="Bus Type" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <input required type="number" value={busForm.totalSeats} onChange={(e) => setBusForm({ ...busForm, totalSeats: e.target.value })} placeholder="Total Seats" className="w-full border rounded-xl px-3 py-2 text-sm" />
            <button className="w-full bg-[#0F2147] text-white font-bold py-2 rounded-xl text-sm">{editBusId ? "Update Bus" : "Save Bus"}</button>
          </form>
          <div className="lg:col-span-2 bg-white rounded-2xl border overflow-x-auto">
            <table className="w-full text-sm">
              <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">Bus No</th><th className="p-3 text-left">Operator</th><th className="p-3 text-left">Type</th><th className="p-3 text-left">Seats</th><th className="p-3 text-right">Actions</th></tr></thead>
              <tbody>
                {buses.map((b) => (
                  <tr key={b.id} className="border-t">
                    <td className="p-3 font-mono font-bold">{b.busNumber}</td>
                    <td className="p-3">{b.operatorName}</td>
                    <td className="p-3 text-xs">{b.busType}</td>
                    <td className="p-3">{b.totalSeats}</td>
                    <td className="p-3 text-right space-x-2">
                      <button onClick={() => { setEditBusId(b.id); setBusForm({ busNumber: b.busNumber, operatorName: b.operatorName, busType: b.busType, totalSeats: b.totalSeats }); }} className="text-amber-600 hover:text-amber-800" title="Edit"><Pencil className="w-4 h-4 inline" /></button>
                      <button onClick={async () => { await api.deleteBus(b.id); refresh(); }} className="text-red-500 hover:text-red-700" title="Delete"><Trash2 className="w-4 h-4 inline" /></button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {tab === "schedules" && (
        <div className="grid lg:grid-cols-3 gap-6">
          <form onSubmit={async (e) => {
            e.preventDefault();
            try {
              const payload = { ...schForm, fare: Number(schForm.fare) };
              if (editSchId) await api.updateSchedule(editSchId, payload);
              else await api.createSchedule(payload);
              setSchForm(EMPTY_SCH); setEditSchId(null); refresh();
            } catch (err) { setError(err.message); }
          }} className="bg-white rounded-2xl p-5 border space-y-2.5 h-fit">
            <div className="flex items-center justify-between">
              <h3 className="font-bold text-[#0F2147] flex items-center gap-1.5">{editSchId ? <Pencil className="w-4 h-4 text-amber-600" /> : <Plus className="w-4 h-4 text-red-600" />} {editSchId ? "Edit Schedule" : "Add Schedule"}</h3>
              {editSchId && <button type="button" onClick={() => { setEditSchId(null); setSchForm(EMPTY_SCH); }} className="text-slate-400 hover:text-slate-700"><X className="w-4 h-4" /></button>}
            </div>
            <div className="grid grid-cols-2 gap-2">
              <input required value={schForm.sourceCity} onChange={(e) => setSchForm({ ...schForm, sourceCity: e.target.value })} placeholder="Source" className="border rounded-lg px-2.5 py-2 text-xs" />
              <input required value={schForm.destinationCity} onChange={(e) => setSchForm({ ...schForm, destinationCity: e.target.value })} placeholder="Destination" className="border rounded-lg px-2.5 py-2 text-xs" />
            </div>
            <input required value={schForm.operatorName} onChange={(e) => setSchForm({ ...schForm, operatorName: e.target.value })} placeholder="Operator" className="w-full border rounded-lg px-2.5 py-2 text-xs" />
            <div className="grid grid-cols-3 gap-2">
              <input required value={schForm.departureTime} onChange={(e) => setSchForm({ ...schForm, departureTime: e.target.value })} placeholder="Dep" className="border rounded-lg px-2.5 py-2 text-xs" />
              <input required value={schForm.arrivalTime} onChange={(e) => setSchForm({ ...schForm, arrivalTime: e.target.value })} placeholder="Arr" className="border rounded-lg px-2.5 py-2 text-xs" />
              <input required type="number" value={schForm.fare} onChange={(e) => setSchForm({ ...schForm, fare: e.target.value })} placeholder="Fare" className="border rounded-lg px-2.5 py-2 text-xs" />
            </div>
            <button className="w-full bg-[#0F2147] text-white font-bold py-2 rounded-xl text-sm">{editSchId ? "Update Schedule" : "Save Schedule"}</button>
          </form>
          <div className="lg:col-span-2 bg-white rounded-2xl border overflow-x-auto">
            <table className="w-full text-sm">
              <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">Route</th><th className="p-3 text-left">Operator</th><th className="p-3 text-left">Timing</th><th className="p-3 text-left">Fare</th><th className="p-3 text-right">Actions</th></tr></thead>
              <tbody>
                {schedules.map((s) => (
                  <tr key={s.id} className="border-t">
                    <td className="p-3 font-bold">{s.sourceCity} → {s.destinationCity}</td>
                    <td className="p-3">{s.operatorName}</td>
                    <td className="p-3 text-xs">{s.departureTime} - {s.arrivalTime}</td>
                    <td className="p-3 font-bold">₹{s.fare}</td>
                    <td className="p-3 text-right space-x-2">
                      <button onClick={() => {
                        setEditSchId(s.id);
                        setSchForm({
                          sourceCity: s.sourceCity, destinationCity: s.destinationCity, operatorName: s.operatorName,
                          busNumber: s.busNumber, busType: s.busType, departureTime: s.departureTime, arrivalTime: s.arrivalTime,
                          duration: s.duration, fare: s.fare, boardingPoints: s.boardingPoints || "", droppingPoints: s.droppingPoints || ""
                        });
                      }} className="text-amber-600 hover:text-amber-800" title="Edit"><Pencil className="w-4 h-4 inline" /></button>
                      <button onClick={async () => { await api.deleteSchedule(s.id); refresh(); }} className="text-red-500 hover:text-red-700" title="Delete"><Trash2 className="w-4 h-4 inline" /></button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {tab === "bookings" && (
        <div className="bg-white rounded-2xl border overflow-x-auto">
          <table className="w-full text-sm">
            <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">PNR</th><th className="p-3 text-left">Passenger</th><th className="p-3 text-left">Route</th><th className="p-3 text-left">Seats</th><th className="p-3 text-left">Status</th></tr></thead>
            <tbody>
              {bookings.map((b) => (
                <tr key={b.pnr} className="border-t">
                  <td className="p-3 font-mono font-bold">{b.pnr}</td>
                  <td className="p-3">{b.passengerName}</td>
                  <td className="p-3">{b.sourceCity} → {b.destinationCity}</td>
                  <td className="p-3">{b.seats}</td>
                  <td className="p-3"><span className={`text-[10px] font-bold px-2 py-0.5 rounded-full ${b.status === "CONFIRMED" ? "bg-emerald-50 text-emerald-700" : "bg-red-50 text-red-600"}`}>{b.status}</span></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {tab === "logs" && (
        <div className="bg-white rounded-2xl border p-5 space-y-2">
          {logs.length === 0 ? <p className="text-xs text-slate-500">No Kafka notification logs yet. Create a booking with Kafka running to populate events.</p> : logs.map((l) => (
            <div key={l.id} className="text-xs p-3 bg-slate-50 rounded-xl border font-mono">
              <span className="font-bold text-emerald-700">[{l.topic}]</span> {l.message}
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
