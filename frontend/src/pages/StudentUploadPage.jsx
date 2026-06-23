import { useEffect, useState } from "react";
import { api } from "../api/client";

const initialForm = { usn: "", name: "", branch: "", yearOfStudy: 1, subject: "" };

export default function StudentUploadPage() {
  const [students, setStudents] = useState([]);
  const [form, setForm] = useState(initialForm);
  const [file, setFile] = useState(null);
  const [message, setMessage] = useState("");

  const loadStudents = () => api.getStudents().then(setStudents);

  useEffect(() => {
    loadStudents();
  }, []);

  const handleCreate = async (event) => {
    event.preventDefault();
    await api.createStudent({ ...form, branch: form.branch.toUpperCase() });
    setForm(initialForm);
    setMessage("Student saved successfully.");
    loadStudents();
  };

  const handleUpload = async () => {
    if (!file) return;
    await api.uploadStudents(file);
    setMessage("CSV uploaded successfully.");
    loadStudents();
  };

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Students</h2>
          <p>Upload and manage student records for seat allocation.</p>
        </div>
      </section>

      <div className="two-column">
        <section className="content-card">
          <div className="content-card-header">
            <div>
              <h3>CSV File Upload</h3>
              <p className="card-subtitle">Upload `usn,branch` or the detailed student CSV format.</p>
            </div>
          </div>
          <div className="drop-zone">
            <div className="drop-zone-icon">U</div>
            <div>
              <p style={{ margin: "0 0 6px", fontWeight: 600 }}>Drop your CSV file here</p>
              <p className="muted" style={{ margin: 0 }}>or choose a file below.</p>
            </div>
            <input type="file" accept=".csv" onChange={(event) => setFile(event.target.files?.[0] || null)} />
            <button className="secondary-button" type="button" onClick={handleUpload} disabled={!file}>
              Upload CSV
            </button>
            {file ? <div className="file-chip">{file.name}</div> : null}
          </div>
        </section>

        <section className="content-card">
          <div className="content-card-header">
            <div>
              <h3>Add Student</h3>
              <p className="card-subtitle">Create an individual student record manually.</p>
            </div>
          </div>
          <form className="form-grid columns-2" onSubmit={handleCreate}>
            <label>
              USN
              <input value={form.usn} onChange={(event) => setForm({ ...form, usn: event.target.value })} required />
            </label>
            <label>
              Name
              <input value={form.name} onChange={(event) => setForm({ ...form, name: event.target.value })} required />
            </label>
            <label>
              Branch
              <input value={form.branch} onChange={(event) => setForm({ ...form, branch: event.target.value })} required />
            </label>
            <label>
              Year
              <input type="number" min="1" value={form.yearOfStudy} onChange={(event) => setForm({ ...form, yearOfStudy: Number(event.target.value) })} required />
            </label>
            <label style={{ gridColumn: "1 / -1" }}>
              Subject
              <input value={form.subject} onChange={(event) => setForm({ ...form, subject: event.target.value })} required />
            </label>
            <div className="page-actions" style={{ gridColumn: "1 / -1" }}>
              <button className="primary-button" type="submit">Add Student</button>
            </div>
          </form>
          {message ? <p className="success-text">{message}</p> : null}
        </section>
      </div>

      <section className="content-card">
        <div className="content-card-header compact">
          <div>
            <h3>Student Records</h3>
            <p className="card-subtitle">{students.length} records available for allocation.</p>
          </div>
        </div>
        <div className="table-wrap">
          <table>
            <thead>
              <tr>
                <th>USN</th>
                <th>Name</th>
                <th>Branch</th>
                <th>Year</th>
                <th>Subject</th>
              </tr>
            </thead>
            <tbody>
              {students.map((student) => (
                <tr key={student.usn}>
                  <td>{student.usn}</td>
                  <td>{student.name}</td>
                  <td>{student.branch}</td>
                  <td>{student.yearOfStudy}</td>
                  <td>{student.subject}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>
    </div>
  );
}
