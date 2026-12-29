import React from "react";
import { Pencil, Trash2, Eye } from "lucide-react";

export default function StudentCard({ student, onView, onEdit, onDelete }) {
  return (
    <div className="bg-white rounded-2xl p-5 border border-slate-200 shadow-sm hover:shadow-md transition">
      <div className="flex items-start justify-between gap-2">
        <div>
          <span className="text-[11px] font-mono font-bold bg-indigo-50 text-indigo-700 px-2 py-0.5 rounded">{student.rollNumber}</span>
          <h3 className="font-extrabold text-slate-900 mt-2">{student.name}</h3>
          <p className="text-xs text-slate-500">{student.email}</p>
        </div>
        <span className="text-xs font-extrabold bg-emerald-50 text-emerald-700 px-2.5 py-1 rounded-lg">{student.cgpa} CGPA</span>
      </div>
      <div className="flex items-center justify-between mt-4 pt-3 border-t text-xs">
        <span className="font-semibold text-slate-600">{student.department} · {student.year}</span>
        <div className="flex gap-2">
          <button onClick={() => onView(student)} className="text-indigo-600 hover:text-indigo-800" title="Details"><Eye className="w-4 h-4" /></button>
          <button onClick={() => onEdit(student)} className="text-amber-600 hover:text-amber-800" title="Edit"><Pencil className="w-4 h-4" /></button>
          <button onClick={() => onDelete(student.id)} className="text-red-500 hover:text-red-700" title="Delete"><Trash2 className="w-4 h-4" /></button>
        </div>
      </div>
    </div>
  );
}
