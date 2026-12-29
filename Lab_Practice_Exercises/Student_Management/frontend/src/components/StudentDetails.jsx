import React from "react";
import { X } from "lucide-react";

export default function StudentDetails({ student, onClose }) {
  if (!student) return null;
  return (
    <div className="fixed inset-0 z-50 bg-black/50 flex items-center justify-center p-4">
      <div className="bg-white rounded-2xl max-w-md w-full p-6 relative shadow-xl">
        <button onClick={onClose} className="absolute right-4 top-4 text-slate-400 hover:text-slate-700"><X className="w-5 h-5" /></button>
        <h3 className="text-xl font-extrabold text-slate-900 mb-3">Student Details</h3>
        <div className="space-y-2 text-sm">
          <p><strong>Roll Number:</strong> {student.rollNumber}</p>
          <p><strong>Full Name:</strong> {student.name}</p>
          <p><strong>Email:</strong> {student.email}</p>
          <p><strong>Department:</strong> {student.department}</p>
          <p><strong>Year:</strong> {student.year}</p>
          <p><strong>CGPA:</strong> {student.cgpa}</p>
        </div>
      </div>
    </div>
  );
}
