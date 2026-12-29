import React, { useState, useEffect } from "react";
import { Award, ShieldCheck, Trash2, Plus } from "lucide-react";
import { smsApi } from "../services/api";
import { FALLBACK_MARKS } from "../data/fallbackData";

export default function MarksPage() {
  const [marks, setMarks] = useState([]);
  const [cbStatus, setCbStatus] = useState(null);
  const [form, setForm] = useState({ rollNumber: "2300030884", studentName: "Macharla Lokesh Babu", courseCode: "CS301", score: 90 });

  const load = () => {
    smsApi.getMarks().then(setMarks).catch(() => setMarks(FALLBACK_MARKS));
    smsApi.checkResilience().then(setCbStatus).catch(() => setCbStatus({ status: "OFFLINE" }));
  };
  useEffect(() => { load(); }, []);

  return (
    <div className="max-w-6xl mx-auto px-4 py-8 space-y-6">
      {cbStatus && (
        <div className="bg-emerald-50 border border-emerald-200 text-emerald-800 rounded-xl px-4 py-3 text-xs flex items-center gap-2">
          <ShieldCheck className="w-4 h-4" /> Resilience4J CircuitBreaker Status: <strong>{cbStatus.status}</strong>
        </div>
      )}
      <div className="grid lg:grid-cols-3 gap-6">
        <form onSubmit={async (e) => { e.preventDefault(); await smsApi.createMarks({ ...form, score: Number(form.score) }); load(); }} className="bg-white rounded-2xl p-5 border space-y-3 h-fit">
          <h2 className="font-extrabold text-slate-900 flex items-center gap-1.5"><Plus className="w-4 h-4 text-indigo-600" /> Record Marks</h2>
          <input required value={form.rollNumber} onChange={(e) => setForm({ ...form, rollNumber: e.target.value })} placeholder="Roll Number" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <input required value={form.studentName} onChange={(e) => setForm({ ...form, studentName: e.target.value })} placeholder="Student Name" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <input required value={form.courseCode} onChange={(e) => setForm({ ...form, courseCode: e.target.value })} placeholder="Course Code" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <input required type="number" min="0" max="100" value={form.score} onChange={(e) => setForm({ ...form, score: e.target.value })} placeholder="Score (0-100)" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <button className="w-full bg-indigo-600 text-white font-bold py-2.5 rounded-xl text-sm">Save Marks</button>
        </form>
        <div className="lg:col-span-2 bg-white rounded-2xl border overflow-x-auto">
          <div className="p-4 border-b font-extrabold flex items-center gap-2"><Award className="w-4 h-4 text-indigo-600" /> Marks & Automatic Grade Sheet</div>
          <table className="w-full text-sm">
            <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">Roll No</th><th className="p-3 text-left">Student</th><th className="p-3 text-left">Course</th><th className="p-3 text-left">Score</th><th className="p-3 text-left">Grade</th><th className="p-3"></th></tr></thead>
            <tbody>
              {marks.map((m) => (
                <tr key={m.id} className="border-t">
                  <td className="p-3 font-mono font-bold">{m.rollNumber}</td>
                  <td className="p-3">{m.studentName}</td>
                  <td className="p-3 font-bold text-indigo-700">{m.courseCode}</td>
                  <td className="p-3">{m.score}</td>
                  <td className="p-3"><span className="bg-emerald-50 text-emerald-700 font-bold text-xs px-2 py-0.5 rounded">{m.grade}</span></td>
                  <td className="p-3 text-right"><button onClick={async () => { await smsApi.deleteMarks(m.id); load(); }} className="text-red-500"><Trash2 className="w-4 h-4" /></button></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
