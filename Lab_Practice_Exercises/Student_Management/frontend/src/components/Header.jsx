import React from "react";
import { Link, useLocation } from "react-router-dom";
import { GraduationCap, Wifi, WifiOff } from "lucide-react";

export default function Header({ online }) {
  const loc = useLocation();
  const cls = (p) => `px-3 py-2 rounded-lg text-sm font-semibold transition ${loc.pathname === p ? "bg-indigo-50 text-indigo-700" : "text-slate-700 hover:bg-slate-100"}`;
  return (
    <header className="sticky top-0 z-30 bg-white border-b border-slate-200 shadow-sm">
      <div className="max-w-7xl mx-auto px-4 h-16 flex items-center justify-between gap-4">
        <Link to="/" className="flex items-center gap-2.5">
          <div className="w-9 h-9 rounded-xl bg-indigo-600 text-white flex items-center justify-center"><GraduationCap className="w-5 h-5" /></div>
          <span className="font-extrabold text-lg text-slate-900">Edu<span className="text-indigo-600">Pulse</span></span>
        </Link>
        <nav className="flex items-center gap-1">
          <Link to="/" className={cls("/")}>Students</Link>
          <Link to="/courses" className={cls("/courses")}>Courses</Link>
          <Link to="/marks" className={cls("/marks")}>Marks</Link>
        </nav>
        <span className={`hidden sm:inline-flex items-center gap-1 text-xs font-bold px-2.5 py-1 rounded-full ${online ? "bg-emerald-50 text-emerald-700 border border-emerald-200" : "bg-amber-50 text-amber-700 border border-amber-200"}`}>
          {online ? <Wifi className="w-3.5 h-3.5" /> : <WifiOff className="w-3.5 h-3.5" />}
          {online ? "API Online (8095)" : "Offline Sample"}
        </span>
      </div>
    </header>
  );
}
