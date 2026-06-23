import { useState } from "react";
import { Navigate, Route, Routes } from "react-router-dom";
import Layout from "./components/Layout";
import LoginPage from "./pages/LoginPage";
import DashboardPage from "./pages/DashboardPage";
import StudentUploadPage from "./pages/StudentUploadPage";
import RoomsPage from "./pages/RoomsPage";
import AllocationPage from "./pages/AllocationPage";
import VisualizationPage from "./pages/VisualizationPage";
import ReportsPage from "./pages/ReportsPage";
import SearchPage from "./pages/SearchPage";
import InvigilatorsPage from "./pages/InvigilatorsPage";

export default function App() {
  const [session, setSession] = useState(() => {
    const raw = window.localStorage.getItem("exam-seat-session");
    return raw ? JSON.parse(raw) : null;
  });

  const handleLogin = (data) => {
    setSession(data);
    window.localStorage.setItem("exam-seat-session", JSON.stringify(data));
  };

  if (!session) {
    return <LoginPage onLogin={handleLogin} />;
  }

  return (
    <Layout>
      <Routes>
        <Route path="/" element={<DashboardPage />} />
        <Route path="/students" element={<StudentUploadPage />} />
        <Route path="/rooms" element={<RoomsPage />} />
        <Route path="/allocation" element={<AllocationPage />} />
        <Route path="/visualization" element={<VisualizationPage />} />
        <Route path="/reports" element={<ReportsPage />} />
        <Route path="/search" element={<SearchPage />} />
        <Route path="/invigilators" element={<InvigilatorsPage />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </Layout>
  );
}
