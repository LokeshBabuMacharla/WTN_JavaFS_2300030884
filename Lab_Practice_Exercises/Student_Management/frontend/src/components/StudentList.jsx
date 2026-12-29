import React, { useState, useEffect } from "react";
import { Search, Plus, Pencil, AlertCircle, X } from "lucide-react";
import { smsApi } from "../services/api";
import { FALLBACK_STUDENTS } from "../data/fallbackData";
import Welcome from "./Welcome";
import StudentCard from "./StudentCard";
import StudentDetails from "./StudentDetails";

const EMPTY = { rollNumber: "", name: "", email: "", department: "CSE", year: "3rd Year", cgpa: 8.5 };

export default function StudentList() {
  const [students, setStudents] = useState([]);
  const [query, setQuery] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [form, setForm] = useState(EMPTY);
  const [editId, setEditId] = useState(null);
  const [selected, setSelected] = useState(null);

  const load = (q = "") => {
    setLoading(true);
    setError("");
    const call = q ? smsApi.searchStudents(q) : smsApi.getStudents();
    call.then(setStudents)
      .catch(() => {
        const list = FALLBACK_STUDENTS.filter((s) =>
          `${s.name} ${s.rollNumber} ${s.department}`.toLowerCase().includes(q.toLowerCase())
        );
        setStudents(list);
        setError("API Gateway (localhost:8095) offline — showing 5 sample students.");
      })
      .finally(() => setLoading(false));
  };

  useEffect(() => { load(); }, []);

  const submit = async (e) => {
    e.preventDefault();
    const payload = { ...form, cgpa: Number(form.cgpa) };
    try {
      if (editId) await smsApi.updateStudent(editId, payload);
      else await smsApi.createStudent(payload);
      setForm(EMPTY); setEditId(null); load(query);
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <Welcome count={students.length} />

      {error && (
        <div className="mb-5 bg-amber-50 border border-amber-200 text-amber-800 rounded-xl px-4 py-3 text-xs flex items-center gap-2">
          <AlertCircle className="w-4 h-4 shrink-0" /> {error}
        </div>
      )}

      <div className="grid lg:grid-cols-3 gap-6">
        <form onSubmit={submit} className="bg-white rounded-2xl p-5 border border-slate-200 space-y-3 h-fit">
          <div className="flex items-center justify-between">
            <h2 className="font-extrabold text-slate-900 flex items-center gap-1.5">
              {editId ? <Pencil className="w-4 h-4 text-amber-600" /> : <Plus className="w-4 h-4 text-indigo-600" />}
              {editId ? "Update Student" : "Register Student"}
            </h2>
            {editId && <button type="button" onClick={() => { setEditId(null); setForm(EMPTY); }}><X className="w-4 h-4 text-slate-400" /></button>}
          </div>
          <input required value={form.rollNumber} onChange={(e) => setForm({ ...form, rollNumber: e.target.value })} placeholder="Roll Number" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <input required value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} placeholder="Full Name" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <input required type="email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} placeholder="Email" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <div className="grid grid-cols-2 gap-2">
            <input required value={form.department} onChange={(e) => setForm({ ...form, department: e.target.value })} placeholder="Dept" className="border rounded-xl px-3 py-2 text-sm" />
            <input required value={form.year} onChange={(e) => setForm({ ...form, year: e.target.value })} placeholder="Year" className="border rounded-xl px-3 py-2 text-sm" />
          </div>
          <input required type="number" step="0.1" min="0" max="10" value={form.cgpa} onChange={(e) => setForm({ ...form, cgpa: e.target.value })} placeholder="CGPA" className="w-full border rounded-xl px-3 py-2 text-sm" />
          <button className="w-full bg-indigo-600 hover:bg-indigo-700 text-white font-bold py-2.5 rounded-xl text-sm">
            {editId ? "Update Student" : "Add Student"}
          </button>
        </form>

        <div className="lg:col-span-2 space-y-4">
          <div className="flex gap-2">
            <div className="relative flex-1">
              <Search className="w-4 h-4 text-slate-400 absolute left-3 top-3" />
              <input value={query} onChange={(e) => { setQuery(e.target.value); load(e.target.value); }} placeholder="Search by name, roll number, or department..." className="w-full border rounded-xl pl-9 pr-3 py-2 text-sm bg-white" />
            </div>
          </div>
          {loading ? (
            <p className="text-sm text-slate-500 py-8 text-center">Loading students...</p>
          ) : (
            <div className="grid sm:grid-cols-2 gap-4">
              {students.map((s) => (
                <StudentCard
                  key={s.id}
                  student={s}
                  onView={setSelected}
                  onEdit={(st) => { setEditId(st.id); setForm({ rollNumber: st.rollNumber, name: st.name, email: st.email, department: st.department, year: st.year, cgpa: st.cgpa }); }}
                  onDelete={async (id) => { try { await smsApi.deleteStudent(id); load(query); } catch (e) { setError(e.message); } }}
                />
              ))}
            </div>
          )}
        </div>
      </div>

      <StudentDetails student={selected} onClose={() => setSelected(null)} />
    </div>
  );
}
