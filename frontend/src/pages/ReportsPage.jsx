import { api } from "../api/client";

function download(content, fileName) {
  const blob = new Blob([content], { type: "text/csv;charset=utf-8;" });
  const url = URL.createObjectURL(blob);
  const anchor = document.createElement("a");
  anchor.href = url;
  anchor.download = fileName;
  anchor.click();
  URL.revokeObjectURL(url);
}

export default function ReportsPage() {
  return (
    <div className="page-stack">
      <section className="page-header">
        <div>
          <h2>Reports</h2>
          <p>Download and share generated seating and attendance data.</p>
        </div>
      </section>

      <section className="content-card">
        <div className="content-card-header compact">
          <div>
            <h3>Exports</h3>
            <p className="card-subtitle">Generated as Excel-compatible CSV files.</p>
          </div>
        </div>
        <div className="button-row">
          <button className="primary-button" type="button" onClick={async () => download(await api.exportSeating(), "seating-plan.csv")}>
            Export Seating Plan
          </button>
          <button className="secondary-button" type="button" onClick={async () => download(await api.exportAttendance(), "attendance-sheet.csv")}>
            Export Attendance Sheet
          </button>
        </div>
      </section>
    </div>
  );
}
