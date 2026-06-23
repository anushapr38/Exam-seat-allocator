import { useEffect, useState } from "react";
import { api } from "../api/client";

const initialRoom = { roomNumber: "", benches: 10, seatsPerBench: 2 };

export default function RoomsPage() {
  const [rooms, setRooms] = useState([]);
  const [form, setForm] = useState(initialRoom);

  const loadRooms = () => api.getRooms().then(setRooms);

  useEffect(() => {
    loadRooms();
  }, []);

  const handleSubmit = async (event) => {
    event.preventDefault();
    await api.createRoom(form);
    setForm(initialRoom);
    loadRooms();
  };

  const handleDelete = async (id) => {
    await api.deleteRoom(id);
    loadRooms();
  };

  const totalBenches = rooms.reduce((sum, room) => sum + room.benches, 0);
  const totalSeats = rooms.reduce((sum, room) => sum + room.capacity, 0);

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Rooms Setup</h2>
          <p>Configure exam rooms with benches and seating capacity.</p>
        </div>
      </section>

      <section className="stats-grid">
        <article className="stat-card"><h3>{rooms.length}</h3><p className="metric-caption">Total Rooms</p></article>
        <article className="stat-card"><h3>{totalBenches}</h3><p className="metric-caption">Total Benches</p></article>
        <article className="stat-card"><h3>{totalSeats}</h3><p className="metric-caption">Total Seats</p></article>
      </section>

      <div className="two-column">
        <section className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Add Room</h3>
              <p className="card-subtitle">Benches will be visualized in a 3-column arrangement.</p>
            </div>
          </div>
          <form className="form-grid" onSubmit={handleSubmit}>
            <label>
              Room Number
              <input value={form.roomNumber} onChange={(event) => setForm({ ...form, roomNumber: event.target.value })} required />
            </label>
            <label>
              Benches
              <input type="number" min="1" value={form.benches} onChange={(event) => setForm({ ...form, benches: Number(event.target.value) })} required />
            </label>
            <label>
              Seats per Bench
              <input type="number" min="1" value={form.seatsPerBench} onChange={(event) => setForm({ ...form, seatsPerBench: Number(event.target.value) })} required />
            </label>
            <button className="primary-button" type="submit">Save Room</button>
          </form>
        </section>

        <section className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Room Summary</h3>
              <p className="card-subtitle">Current capacity coverage across configured rooms.</p>
            </div>
          </div>
          <div className="kpi-inline">
            {rooms.slice(0, 5).map((room) => (
              <div key={room.id} className="kpi-inline-row">
                <span>{room.roomNumber}</span>
                <span className="badge blue">{room.capacity} seats</span>
              </div>
            ))}
            {!rooms.length ? <p className="muted" style={{ margin: 0 }}>No rooms configured yet.</p> : null}
          </div>
        </section>
      </div>

      <section className="content-card">
        <div className="content-card-header compact">
          <div>
            <h3>Room List</h3>
            <p className="card-subtitle">{rooms.length} room{rooms.length !== 1 ? "s" : ""} configured.</p>
          </div>
        </div>
        <div className="table-wrap">
          <table>
            <thead>
              <tr>
                <th>Room</th>
                <th>Benches</th>
                <th>Seats / Bench</th>
                <th>Capacity</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {rooms.map((room) => (
                <tr key={room.id}>
                  <td>{room.roomNumber}</td>
                  <td>{room.benches}</td>
                  <td>{room.seatsPerBench}</td>
                  <td><span className="badge blue">{room.capacity} seats</span></td>
                  <td>
                    <button className="ghost-button" type="button" onClick={() => handleDelete(room.id)}>
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>
    </div>
  );
}
