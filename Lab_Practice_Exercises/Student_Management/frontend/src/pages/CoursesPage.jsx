import React, { useState, useEffect } from "react";
import { BookOpen, Trash2, Plus } from "lucide-react";
import { smsApi } from "../services/api";
import { FALLBACK_COURSES } from "../data/fallbackData";

export default function CoursesPage() {
  const [courses, setCourses] = useState([]);
  const [form, setForm] = useState({ code: "", title: "", department: "CSE", instructor: "", credits: 4 });

  const load = () => smsApi.getCourses().then(setCourses).catch(() => setCourses(FALLBACK_COURSES));
  useEffect(() => { load(); }, []);

  return (
    <div className="max-w-6xl mx-auto px-4 py-8 grid lg:grid-cols-3 gap-6">
      <form onSubmit={async (e) => { e.preventDefault(); await smsApi.createCourse({ ...form, credits: Number(form.credits) }); setForm({ code: "", title: "", department: "CSE", instructor: "", credits: 4 }); load(); }} className="bg-white rounded-2xl p-5 border space-y-3 h-fit">
        <h2 className="font-extrabold text-slate-900 flex items-center gap-1.5"><Plus className="w-4 h-4 text-indigo-600" /> Add Course</h2>
        <input required value={form.code} onChange={(e) => setForm({ ...form, code: e.target.value })} placeholder="Code (e.g. CS304)" className="w-full border rounded-xl px-3 py-2 text-sm" />
        <input required value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} placeholder="Course Title" className="w-full border rounded-xl px-3 py-2 text-sm" />
        <input required value={form.department} onChange={(e) => setForm({ ...form, department: e.target.value })} placeholder="Department" className="w-full border rounded-xl px-3 py-2 text-sm" />
        <input required value={form.instructor} onChange={(e) => setForm({ ...form, instructor: e.target.value })} placeholder="Instructor" className="w-full border rounded-xl px-3 py-2 text-sm" />
        <input required type="number" value={form.credits} onChange={(e) => setForm({ ...form, credits: e.target.value })} placeholder="Credits" className="w-full border rounded-xl px-3 py-2 text-sm" />
        <button className="w-full bg-indigo-600 text-white font-bold py-2.5 rounded-xl text-sm">Save Course</button>
      </form>
      <div className="lg:col-span-2 bg-white rounded-2xl border overflow-x-auto">
        <div className="p-4 border-b font-extrabold flex items-center gap-2"><BookOpen className="w-4 h-4 text-indigo-600" /> Course Catalog</div>
        <table className="w-full text-sm">
          <thead className="bg-slate-50 text-xs text-slate-500 uppercase"><tr><th className="p-3 text-left">Code</th><th className="p-3 text-left">Title</th><th className="p-3 text-left">Instructor</th><th className="p-3 text-left">Credits</th><th className="p-3"></th></tr></thead>
          <tbody>
            {courses.map((c) => (
              <tr key={c.id} className="border-t">
                <td className="p-3 font-mono font-bold text-indigo-700">{c.code}</td>
                <td className="p-3 font-semibold">{c.title}</td>
                <td className="p-3 text-xs">{c.instructor}</td>
                <td className="p-3">{c.credits}</td>
                <td className="p-3 text-right"><button onClick={async () => { await smsApi.deleteCourse(c.id); load(); }} className="text-red-500"><Trash2 className="w-4 h-4" /></button></td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
