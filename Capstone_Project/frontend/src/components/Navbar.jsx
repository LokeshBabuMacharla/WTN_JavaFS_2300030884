import React from "react";
import { Link, useNavigate, useLocation } from "react-router-dom";
import { Bus, Ticket, Tag, ShieldCheck, LogOut, User, Wifi, WifiOff } from "lucide-react";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { user, logout, isAdminOrOperator, backendOnline } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();

  const linkClass = (path) =>
    `flex items-center gap-1.5 text-sm font-semibold px-3 py-2 rounded-lg transition ${
      location.pathname === path ? "bg-red-50 text-red-600" : "text-slate-700 hover:bg-slate-100"
    }`;

  return (
    <header className="sticky top-0 z-40 bg-white/95 backdrop-blur border-b border-slate-200 shadow-sm">
      <div className="max-w-7xl mx-auto px-4 h-16 flex items-center justify-between gap-4">
        <Link to="/" className="flex items-center gap-2.5">
          <div className="w-10 h-10 rounded-xl bg-gradient-to-br from-red-600 to-red-700 flex items-center justify-center text-white shadow">
            <Bus className="w-5 h-5" />
          </div>
          <div className="leading-tight">
            <span className="font-extrabold text-lg text-[#0F2147]">Route<span className="text-red-600">Pulse</span></span>
            <p className="text-[10px] font-medium text-slate-500 -mt-0.5">Live Microservices Edition</p>
          </div>
        </Link>

        <nav className="hidden md:flex items-center gap-1">
          <Link to="/" className={linkClass("/")}>Bus Tickets</Link>
          <Link to="/offers" className={linkClass("/offers")}><Tag className="w-4 h-4" /> Offers</Link>
          <Link to="/trips" className={linkClass("/trips")}><Ticket className="w-4 h-4" /> My Trips</Link>
          {isAdminOrOperator && (
            <Link to="/admin" className={linkClass("/admin")}>
              <ShieldCheck className="w-4 h-4 text-emerald-600" /> Admin Panel
            </Link>
          )}
        </nav>

        <div className="flex items-center gap-2.5">
          <span
            title={backendOnline ? "Connected to Spring Boot API Gateway (localhost:8090)" : "Backend offline — start microservices on port 8090"}
            className={`hidden sm:inline-flex items-center gap-1 text-[11px] font-semibold px-2.5 py-1 rounded-full ${
              backendOnline ? "bg-emerald-50 text-emerald-700 border border-emerald-200" : "bg-amber-50 text-amber-700 border border-amber-200"
            }`}
          >
            {backendOnline ? <Wifi className="w-3 h-3" /> : <WifiOff className="w-3 h-3" />}
            {backendOnline ? "API Online" : "Gateway Offline"}
          </span>

          {user ? (
            <div className="flex items-center gap-2">
              <div className="hidden sm:block text-right leading-tight">
                <p className="text-xs font-bold text-[#0F2147]">{user.fullName}</p>
                <span className="text-[10px] font-bold uppercase px-1.5 py-0.5 rounded bg-slate-100 text-slate-600">{user.role}</span>
              </div>
              <button
                onClick={() => { logout(); navigate("/"); }}
                className="p-2 rounded-lg text-slate-500 hover:text-red-600 hover:bg-red-50 transition"
                title="Logout"
              >
                <LogOut className="w-4 h-4" />
              </button>
            </div>
          ) : (
            <Link to="/login" className="inline-flex items-center gap-1.5 bg-[#0F2147] hover:bg-slate-800 text-white text-sm font-semibold px-4 py-2 rounded-xl transition">
              <User className="w-4 h-4" /> Login
            </Link>
          )}
        </div>
      </div>
    </header>
  );
}
