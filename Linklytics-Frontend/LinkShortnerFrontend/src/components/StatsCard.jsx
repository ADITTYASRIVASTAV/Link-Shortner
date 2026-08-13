export default function StatsCard({ icon, label, value, color = 'indigo' }) {
  return (
    <div className={`stats-card stats-card-${color}`}>
      <div className="stats-card-icon">
        {icon}
      </div>
      <div className="stats-card-content">
        <p className="stats-card-value">{value}</p>
        <p className="stats-card-label">{label}</p>
      </div>
    </div>
  );
}
