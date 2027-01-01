import Card from "./Card.jsx";
import { getIssueCounts } from "../data/dashboardData.js";

export default function DashboardStats({ issues }) {
    const counts = getIssueCounts(issues);
    const stats = [
        { label: "Total reports", value: counts.total, icon: "≡", tone: "blue" },
        { label: "In progress", value: counts.inProgress, icon: "↻", tone: "amber" },
        { label: "Resolved or closed", value: counts.resolved, icon: "✓", tone: "green" }
    ];
    return <section className="dashboard-stats" aria-label="Report statistics">
        {stats.map(stat => <Card className="dashboard-stat" key={stat.label}>
            <span className={`stat-icon stat-${stat.tone}`} aria-hidden="true">{stat.icon}</span>
            <div><small>{stat.label}</small><strong>{stat.value}</strong></div>
        </Card>)}
    </section>;
}
