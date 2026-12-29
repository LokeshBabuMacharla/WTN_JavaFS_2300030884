import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Lock, AlertCircle } from "lucide-react";
import { useAuth } from "../context/AuthContext";

export default function AuthPage() {
  const { login, register } = useAuth();
  const navigate = useNavigate();
  const [isRegister, setIsRegister] = useState(false);
  const [fullName, setFullName] = useState("");
  const [email, setEmail] = useState("admin@routepulse.in");
  const [phone, setPhone] = useState("");
  const [password, setPassword] = useState("admin123");
  const [role, setRole] = useState("PASSENGER");
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const res = isRegister
        ? await register({ fullName, email, phone, password, role })
        : await login(email, password);
      if (res.role === "ADMIN" || res.role === "OPERATOR") navigate("/admin");
      else navigate("/");
    } catch (err) {
      setError(err.message || "Authentication failed. Ensure Auth Service (8081) & API Gateway (8090) are running.");
    }
  };

  return (
    <div className="max-w-md mx-auto px-4 py-14">
      <div className="bg-white rounded-3xl p-7 border border-slate-200 shadow-lg">
        <div className="flex items-center gap-2 mb-4">
          <div className="w-10 h-10 rounded-xl bg-red-50 flex items-center justify-center text-red-600"><Lock className="w-5 h-5" /></div>
          <div>
            <h1 className="text-xl font-extrabold text-[#0F2147]">{isRegister ? "Create Account" : "Sign in to RoutePulse"}</h1>
            <p className="text-xs text-slate-500">JWT Auth via Spring Security (port 8090)</p>
          </div>
        </div>

        {error && (
          <div className="mb-4 bg-red-50 border border-red-200 text-red-700 rounded-xl px-3 py-2 text-xs flex items-center gap-2">
            <AlertCircle className="w-4 h-4 shrink-0" /> {error}
          </div>
        )}

        <form onSubmit={handleSubmit} className="space-y-3">
          {isRegister && (
            <>
              <input required value={fullName} onChange={(e) => setFullName(e.target.value)} placeholder="Full Name" className="w-full border rounded-xl px-3 py-2.5 text-sm" />
              <input required value={phone} onChange={(e) => setPhone(e.target.value)} placeholder="Phone Number" className="w-full border rounded-xl px-3 py-2.5 text-sm" />
              <select value={role} onChange={(e) => setRole(e.target.value)} className="w-full border rounded-xl px-3 py-2.5 text-sm">
                <option value="PASSENGER">Passenger Role</option>
                <option value="OPERATOR">Bus Operator Role</option>
              </select>
            </>
          )}
          <input required type="email" value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email Address" className="w-full border rounded-xl px-3 py-2.5 text-sm" />
          <input required type="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Password" className="w-full border rounded-xl px-3 py-2.5 text-sm" />
          <button className="w-full bg-red-600 hover:bg-red-700 text-white font-bold py-2.5 rounded-xl text-sm">
            {isRegister ? "Register & Get JWT" : "Login & Get JWT"}
          </button>
        </form>

        <button onClick={() => setIsRegister(!isRegister)} className="w-full text-center text-xs font-semibold text-[#0F2147] mt-4 hover:underline">
          {isRegister ? "Already have an account? Sign in" : "New here? Create a Passenger or Operator account"}
        </button>

        <div className="mt-5 pt-4 border-t text-[11px] text-slate-500 space-y-1">
          <p className="font-bold text-slate-600">Seeded Accounts (from DataInitializer.java):</p>
          <p>Admin: <code>admin@routepulse.in</code> / <code>admin123</code></p>
          <p>Operator: <code>operator@routepulse.in</code> / <code>operator123</code></p>
          <p>Passenger: <code>lokesh@klu.in</code> / <code>pass123</code></p>
        </div>
      </div>
    </div>
  );
}
