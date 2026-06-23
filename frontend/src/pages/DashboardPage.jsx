import { useEffect, useState } from "react";
import { api } from "../api/client";
import MetricCard from "../components/MetricCard";

export default function DashboardPage() {
  const [dashboard, setDashboard] = useState(null);

  useEffect(() => {
    api.getDashboard().then(setDashboard);
  }, []);

  if (!dashboard) return <div className="content-card">Loading dashboard...</div>;

  const completion = dashboard.totalStudents > 0 ? Math.round((dashboard.allocatedSeats / dashboard.totalStudents) * 100) : 0;
  const status = dashboard.allocatedSeats === 0 ? "Pending" : dashboard.allocatedSeats >= dashboard.totalStudents ? "Completed" : "Partial";
  const statusClass = status === "Completed" ? "status-complete" : status === "Partial" ? "status-partial" : "status-pending";
  const badgeClass = status === "Completed" ? "complete" : status === "Partial" ? "partial" : "pending";

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Dashboard</h2>
          <p>Overview of the exam seat allocation system.</p>
        </div>
      </section>

      <section className="metric-grid">
        <MetricCard label="Total Students" value={dashboard.totalStudents} caption="Registered students" tone="blue" icon="S" />
        <MetricCard label="Total Rooms" value={dashboard.totalRooms} caption="Exam rooms" tone="purple" icon="R" />
        <MetricCard label="Total Seats" value={dashboard.totalCapacity} caption="Available seats" tone="amber" icon="T" />
        <MetricCard label="Allocated" value={dashboard.allocatedSeats} caption={`${dashboard.allocatedSeats} of ${dashboard.totalStudents}`} tone="green" icon="A" />
      </section>

      <section className={`hero-card status-card ${statusClass}`}>
        <div className="status-row">
          <div className="page-section">
            <div style={{ display: "flex", gap: "12px", alignItems: "flex-start" }}>
              <span className={`status-badge ${badgeClass}`}>{status.slice(0, 1)}</span>
              <div>
                <h3 style={{ margin: "0 0 6px" }}>Allocation Status: {status}</h3>
                <p className="muted" style={{ margin: 0 }}>
                  {status === "Completed"
                    ? "All students have been assigned seats."
                    : status === "Partial"
                      ? `${dashboard.totalStudents - dashboard.allocatedSeats} students still need seat assignment.`
                      : "No allocations have been made yet."}
                </p>
              </div>
            </div>
          </div>
          <div className="status-percent">
            <strong>{completion}%</strong>
            <span className="muted">Complete</span>
          </div>
        </div>
        <div className="progress-track" style={{ marginTop: "18px" }}>
          <div className={`progress-bar ${badgeClass}`} style={{ width: `${completion}%` }} />
        </div>
      </section>

      <section className="card-grid two">
        <article className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Quick Actions</h3>
              <p className="card-subtitle">Common tasks to manage allocations.</p>
            </div>
          </div>
          <div className="list-stack">
            <div className="info-chip">Upload Students CSV</div>
            <div className="info-chip">Setup Rooms & Benches</div>
            <div className="info-chip">Run Allocation</div>
            <div className="info-chip">View Seat Layout</div>
          </div>
        </article>

        <article className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>System Summary</h3>
              <p className="card-subtitle">Operational readiness for the active exam setup.</p>
            </div>
          </div>
          <div className="kpi-inline">
            <div className="kpi-inline-row"><span>Unallocated Students</span><strong>{dashboard.totalStudents - dashboard.allocatedSeats}</strong></div>
            <div className="kpi-inline-row"><span>Invigilator Assignments</span><strong>{dashboard.invigilatorAssignments}</strong></div>
            <div className="kpi-inline-row"><span>Capacity Coverage</span><strong>{dashboard.totalCapacity >= dashboard.totalStudents ? "Ready" : "Low"}</strong></div>
          </div>
        </article>
      </section>
    </div>
  );
}
