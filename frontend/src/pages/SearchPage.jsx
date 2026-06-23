import { useState } from "react";
import { api } from "../api/client";

export default function SearchPage() {
  const [usn, setUsn] = useState("");
  const [result, setResult] = useState(null);
  const [error, setError] = useState("");

  const handleSearch = async (event) => {
    event.preventDefault();
    setError("");
    try {
      setResult(await api.searchStudent(usn.toUpperCase()));
    } catch {
      setResult(null);
      setError("Seat details not found for this USN.");
    }
  };

  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Student Search</h2>
          <p>Search seat details by USN or roll number.</p>
        </div>
      </section>

      <section className="content-card">
        <div className="content-card-header compact">
          <div>
            <h3>Search Seat Details</h3>
            <p className="card-subtitle">Enter a USN to locate the student seat instantly.</p>
          </div>
        </div>
        <form className="search-row" onSubmit={handleSearch}>
          <input value={usn} onChange={(event) => setUsn(event.target.value)} placeholder="Enter USN" />
          <button className="primary-button" type="submit">Search Seat</button>
        </form>

        {error ? <p className="error-text">{error}</p> : null}
        {result ? (
          <div className="search-result">
            <h3>{result.studentName}</h3>
            <p>{result.usn}</p>
            <p>Room {result.roomNumber} | Bench {result.benchNumber} | Seat {result.seatNumberOnBench}</p>
            <p>Grid Position: Row {result.rowNumber}, Column {result.columnNumber}</p>
          </div>
        ) : null}
      </section>
    </div>
  );
}
