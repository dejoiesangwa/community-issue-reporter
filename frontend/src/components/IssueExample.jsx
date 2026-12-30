import Card from "./Card.jsx";
import StatusBadge from "./StatusBadge.jsx";
import StatusProgress from "./StatusProgress.jsx";

export default function IssueExample() {
    return <div className="hero-visual">
        <Card className="example-card">
            <div className="example-top"><span>Example report</span><StatusBadge status="PROGRESS" /></div>
            <h2>Broken streetlight</h2>
            <p>Public lighting · Main Street</p>
            <hr />
            <StatusProgress status="PROGRESS" />
            <div className="example-assignee"><span className="avatar" aria-hidden="true">DN</span><div><small>Assigned to</small><strong>Daniel N.</strong></div></div>
        </Card>
    </div>;
}
