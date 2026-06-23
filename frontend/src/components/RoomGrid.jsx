const branchPalette = {
  AI: "#8b5cf6",
  BT: "#d97706",
  CD: "#ec4899",
  CE: "#f43f5e",
  CH: "#84cc16",
  CS: "#3b82f6",
  CSE: "#3b82f6",
  CV: "#f97316",
  EC: "#10b981",
  ECE: "#10b981",
  EE: "#6366f1",
  EEE: "#6366f1",
  IS: "#06b6d4",
  ISE: "#06b6d4",
  ME: "#ef4444",
  EMPTY: "#d1d5db"
};

export default function RoomGrid({ room }) {
  const benches = room.seats.reduce((accumulator, seat) => {
    const key = String(seat.benchNumber);
    if (!accumulator[key]) {
      accumulator[key] = {
        benchNumber: seat.benchNumber,
        rowNumber: seat.rowNumber,
        columnNumber: seat.columnNumber,
        seats: []
      };
    }
    accumulator[key].seats.push(seat);
    return accumulator;
  }, {});

  const orderedBenches = Object.values(benches).sort((left, right) => left.benchNumber - right.benchNumber);
  const rows = orderedBenches.reduce((accumulator, bench) => {
    const key = String(bench.rowNumber);
    if (!accumulator[key]) {
      accumulator[key] = [];
    }
    accumulator[key].push(bench);
    return accumulator;
  }, {});

  const orderedRows = Object.entries(rows)
    .sort((left, right) => Number(left[0]) - Number(right[0]))
    .map(([, rowBenches]) => rowBenches.sort((left, right) => left.columnNumber - right.columnNumber));

  return (
    <section className="room-card">
      <div className="room-card-header">
        <div>
          <h3>{room.roomNumber}</h3>
          <p className="muted">{room.allocatedCount} / {room.capacity} seats filled</p>
        </div>
        <span className="room-pill">3-column bench view</span>
      </div>

      <div className="classroom-grid">
        {orderedRows.map((rowBenches, rowIndex) => (
          <div key={`${room.roomNumber}-row-${rowIndex + 1}`} className="classroom-row">
            <div className="row-label">Row {rowIndex + 1}</div>
            <div className="bench-grid">
              {rowBenches.map((bench) => (
                <article key={`${room.roomNumber}-${bench.benchNumber}`} className="bench-card">
                  <div className="bench-header">
                    <strong>Bench {bench.benchNumber}</strong>
                    <span>Column {bench.columnNumber}</span>
                  </div>

                  <div className="bench-seat-row">
                    {bench.seats
                      .sort((left, right) => left.seatNumberOnBench - right.seatNumberOnBench)
                      .map((seat) => {
                        const branchColor = branchPalette[seat.branch] || "#94a3b8";
                        return (
                          <article
                            key={`${room.roomNumber}-${seat.overallSeatNumber}`}
                            className={seat.emptySeat ? "seat-tile empty" : "seat-tile"}
                            style={{ backgroundColor: seat.emptySeat ? undefined : branchColor }}
                          >
                            <small className="seat-index">Seat {seat.seatNumberOnBench}</small>
                            <strong>{seat.usn}</strong>
                            <span>{seat.branch}</span>
                          </article>
                        );
                      })}
                  </div>
                </article>
              ))}
            </div>
          </div>
        ))}
      </div>
    </section>
  );
}
