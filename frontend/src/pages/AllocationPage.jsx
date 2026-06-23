import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function AllocationPage() {
  const [allocation, setAllocation] = useState(null);
  const [loading, setLoading] = useState(false);
  const [clearing, setClearing] = useState(false);
  const [message, setMessage] = useState("");

  useEffect(() => {
    api.getAllocation().then(setAllocation).catch(() => setAllocation(null));
  }, []);

  const handleGenerate = async () => {
    setLoading(true);
    setMessage("");
    try {
      setAllocation(await api.generateAllocation());
      setMessage("Seating allocation generated successfully.");
    } finally {
      setLoading(false);
    }
  };

  const handleClear = async () => {
    setClearing(true);
    setMessage("");
    try {
      await api.clearAllocation();
      setAllocation(null);
      setMessage("Allocation cleared successfully.");
    } finally {
      setClearing(false);
    }
  };

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Allocation Control</h2>
          <p>Select the current dataset and run the seat allocation engine.</p>
        </div>
        <div className="button-row">
          <button className="danger-button" type="button" onClick={handleClear} disabled={clearing || loading || !allocation}>
            {clearing ? "Clearing..." : "Clear Allocation"}
          </button>
          <button className="primary-button" type="button" onClick={handleGenerate} disabled={loading || clearing}>
            {loading ? "Generating..." : "Run Allocation"}
          </button>
        </div>
      </section>

      {message ? <p className="success-text">{message}</p> : null}

      <section className="content-card">
        <div className="content-card-header compact">
          <div>
            <h3>Allocation Rules</h3>
            <p className="card-subtitle">Branch order preservation, bench-first fill, room capacity checks, and deterministic output.</p>
          </div>
        </div>
        <div className="info-box">
          Seats fill bench-wise while preserving branch sequence, avoiding duplicate branches on the same bench where possible, and moving to the next room only after the current room is completed.
        </div>
      </section>

      {allocation ? (
        <section className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Allocation Summary</h3>
              <p className="card-subtitle">Current seat generation result.</p>
            </div>
          </div>

          <div className="stats-grid">
            <div className="stat-card"><h3>{allocation.totalStudents}</h3><p className="metric-caption">Total Students</p></div>
            <div className="stat-card"><h3>{allocation.allocatedStudents}</h3><p className="metric-caption">Allocated</p></div>
            <div className="stat-card"><h3>{allocation.unallocatedStudents}</h3><p className="metric-caption">Unallocated</p></div>
          </div>

          {allocation.warnings?.length ? (
            <div className="warning-box">
              {allocation.warnings.map((warning) => <p key={warning}>{warning}</p>)}
            </div>
          ) : null}

          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>Room</th>
                  <th>Allocated</th>
                  <th>Capacity</th>
                </tr>
              </thead>
              <tbody>
                {allocation.rooms.map((room) => (
                  <tr key={room.roomNumber}>
                    <td>{room.roomNumber}</td>
                    <td>{room.allocatedCount}</td>
                    <td>{room.capacity}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>
      ) : null}
    </div>
  );
}
