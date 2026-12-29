import React, { useState, useEffect } from "react";
import { HashRouter, Routes, Route } from "react-router-dom";
import Header from "./components/Header";
import Footer from "./components/Footer";
import StudentList from "./components/StudentList";
import CoursesPage from "./pages/CoursesPage";
import MarksPage from "./pages/MarksPage";
import { smsApi } from "./services/api";

export default function App() {
  const [online, setOnline] = useState(false);
  useEffect(() => { smsApi.checkHealth().then(setOnline); }, []);

  return (
    <HashRouter>
      <div className="min-h-screen flex flex-col">
        <Header online={online} />
        <main className="flex-1">
          <Routes>
            <Route path="/" element={<StudentList />} />
            <Route path="/courses" element={<CoursesPage />} />
            <Route path="/marks" element={<MarksPage />} />
          </Routes>
        </main>
        <Footer />
      </div>
    </HashRouter>
  );
}
