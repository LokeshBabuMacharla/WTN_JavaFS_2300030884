import React, { createContext, useContext, useState, useEffect } from "react";
import { api } from "../services/api";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    try {
      const saved = localStorage.getItem("rp_user");
      return saved ? JSON.parse(saved) : null;
    } catch {
      return null;
    }
  });
  const [backendOnline, setBackendOnline] = useState(null);

  useEffect(() => {
    api.checkGatewayHealth().then(setBackendOnline);
  }, []);

  const saveSession = (authRes) => {
    localStorage.setItem("rp_token", authRes.token);
    const u = {
      userId: authRes.userId,
      fullName: authRes.fullName,
      email: authRes.email,
      phone: authRes.phone,
      role: authRes.role,
    };
    localStorage.setItem("rp_user", JSON.stringify(u));
    setUser(u);
  };

  const login = async (email, password) => {
    const res = await api.login({ email, password });
    saveSession(res);
    return res;
  };

  const register = async (payload) => {
    const res = await api.register(payload);
    saveSession(res);
    return res;
  };

  const logout = () => {
    localStorage.removeItem("rp_token");
    localStorage.removeItem("rp_user");
    setUser(null);
  };

  const isAdminOrOperator = user && (user.role === "ADMIN" || user.role === "OPERATOR");

  return (
    <AuthContext.Provider value={{ user, login, register, logout, isAdminOrOperator, backendOnline }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
