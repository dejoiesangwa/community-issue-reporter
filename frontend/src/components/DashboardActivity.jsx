import Card from "./Card.jsx";
import StatusBadge from "./StatusBadge.jsx";
import { getRecentActivity } from "../data/dashboardData.js";

export default function DashboardActivity({ issues, history }) {
    const activity = getRecentActivity(issues, history);
    return <Card className="dashboard-panel">
        <div className="dashboard-panel-heading"><h2>Latest activity</h2><p>Status updates</p></div>
        {activity.length === 0 && <p className="dashboard-empty">No status updates yet.</p>}
        {activity.map(entry => {
            const issue = issues.find(item => item.id === entry.issueId);
            return <article className="dashboard-activity" key={entry.id}>
                <span className="activity-dot" aria-hidden="true"></span>
                <div><h3>{issue.title}</h3><StatusBadge status={entry.newStatus} /><small>{entry.dateUpdated.slice(0, 10)} · {entry.dateUpdated.slice(11, 16)}</small></div>
            </article>;
        })}
    </Card>;
}
