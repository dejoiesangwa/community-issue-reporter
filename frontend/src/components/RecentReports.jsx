import Card from "./Card.jsx";
import StatusBadge from "./StatusBadge.jsx";
import StatusProgress from "./StatusProgress.jsx";

export default function RecentReports({ issues }) {
    return <Card className="dashboard-panel">
        <div className="dashboard-panel-heading"><h2>Recent reports</h2><p>Your latest submitted issues</p><a href="#/citizen/reports">View all reports</a></div>
        {issues.length === 0 && <p className="dashboard-empty">No reports yet.</p>}
        {issues.slice(0, 3).map(issue => (
            <article className="dashboard-report" key={issue.id}>
                <div className="dashboard-report-top">
                    <div><h3>{issue.title}</h3><p>{issue.category.title} · #{issue.id}</p></div>
                    <StatusBadge status={issue.status} />
                </div>
                <StatusProgress status={issue.status} />
                <small>Reported {issue.dateReported}</small>
            </article>
        ))}
    </Card>;
}
