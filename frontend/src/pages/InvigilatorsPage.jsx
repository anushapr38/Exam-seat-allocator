import { useEffect, useState } from "react";
import { api } from "../api/client";

const initialForm = { facultyName: "", facultyCode: "", roomNumber: "", examDate: "" };

export default function InvigilatorsPage() {
  const [assignments, setAssignments] = useState([]);
  const [form, setForm] = useState(initialForm);

  const loadAssignments = () => api.getInvigilators().then(setAssignments);

  useEffect(() => {
    loadAssignments();
  }, []);

  const handleSubmit = async (event) => {
    event.preventDefault();
    await api.createInvigilator(form);
    setForm(initialForm);
    loadAssignments();
  };

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Invigilators</h2>
          <p>Assign faculty members to rooms and examination dates.</p>
        </div>
      </section>

      <div className="two-column">
        <section className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Create Assignment</h3>
              <p className="card-subtitle">Map faculty to the room and exam date.</p>
            </div>
          </div>
          <form className="form-grid" onSubmit={handleSubmit}>
            <label>
              Faculty Name
              <input value={form.facultyName} onChange={(event) => setForm({ ...form, facultyName: event.target.value })} required />
            </label>
            <label>
              Faculty Code
              <input value={form.facultyCode} onChange={(event) => setForm({ ...form, facultyCode: event.target.value })} required />
            </label>
            <label>
              Room Number
              <input value={form.roomNumber} onChange={(event) => setForm({ ...form, roomNumber: event.target.value })} required />
            </label>
            <label>
              Exam Date
              <input type="date" value={form.examDate} onChange={(event) => setForm({ ...form, examDate: event.target.value })} required />
            </label>
            <button className="primary-button" type="submit">Save Assignment</button>
          </form>
        </section>

        <section className="content-card">
          <div className="content-card-header compact">
            <div>
              <h3>Schedule</h3>
              <p className="card-subtitle">{assignments.length} invigilator assignment{assignments.length !== 1 ? "s" : ""}.</p>
            </div>
          </div>
          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>Faculty</th>
                  <th>Code</th>
                  <th>Room</th>
                  <th>Date</th>
                </tr>
              </thead>
              <tbody>
                {assignments.map((assignment) => (
                  <tr key={assignment.id}>
                    <td>{assignment.facultyName}</td>
                    <td>{assignment.facultyCode}</td>
                    <td>{assignment.roomNumber}</td>
                    <td>{assignment.examDate}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>
      </div>
    </div>
  );
}
