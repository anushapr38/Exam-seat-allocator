import { useEffect, useState } from "react";
import { api } from "../api/client";
import RoomGrid from "../components/RoomGrid";

export default function VisualizationPage() {
  const [allocation, setAllocation] = useState(null);
  const [roomNumber, setRoomNumber] = useState("");

  useEffect(() => {
    api.getAllocation().then((data) => {
      setAllocation(data);
      setRoomNumber(data?.rooms?.[0]?.roomNumber || "");
    }).catch(() => setAllocation(null));
  }, []);

  const room = allocation?.rooms?.find((item) => item.roomNumber === roomNumber) || allocation?.rooms?.[0] || null;
  const branches = [...new Set((room?.seats || []).filter((seat) => !seat.emptySeat).map((seat) => seat.branch))].sort();

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Seat Visualization</h2>
          <p>Visual bench layout with color-coded branches.</p>
        </div>
      </section>

      {!allocation?.rooms?.length ? <div className="content-card empty-state"><h3>No allocations yet</h3><p>Please run allocation first.</p></div> : null}

      {allocation?.rooms?.length ? (
        <>
          <section className="content-card">
            <div className="visual-toolbar">
              <label className="field-group">
                Select Room
                <select value={roomNumber} onChange={(event) => setRoomNumber(event.target.value)}>
                  {allocation.rooms.map((item) => (
                    <option key={item.roomNumber} value={item.roomNumber}>{item.roomNumber}</option>
                  ))}
                </select>
              </label>
              <div className="field-group">
                <span>Allocated Seats</span>
                <div className="info-chip">{room?.allocatedCount || 0} / {room?.capacity || 0}</div>
              </div>
              <div className="field-group">
                <span>View Mode</span>
                <div className="info-chip">3-column bench layout</div>
              </div>
            </div>
          </section>

          <section className="content-card">
            <div className="content-card-header compact">
              <div>
                <h3>Branch Color Legend</h3>
                <p className="card-subtitle">Branch colors used in the active room layout.</p>
              </div>
            </div>
            <div className="legend-row">
              {branches.map((branch) => (
                <span key={branch} className="legend-chip">{branch}</span>
              ))}
              <span className="legend-chip">EMPTY</span>
            </div>
          </section>

          {room ? <RoomGrid room={room} /> : null}
        </>
      ) : null}
    </div>
  );
}
