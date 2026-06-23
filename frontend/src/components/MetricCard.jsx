export default function MetricCard({ label, value, caption, tone = "blue", icon = label.slice(0, 1) }) {
  return (
    <article className="metric-card">
      <div className="metric-card-header">
        <p className="metric-label">{label}</p>
        <span className={`metric-icon ${tone}`}>{icon}</span>
      </div>
      <h3>{value}</h3>
      <p className="metric-caption">{caption}</p>
    </article>
  );
}
