import Card from "./Card.jsx";
import StatusBadge from "./StatusBadge.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import { canEditIssue } from "../data/issueData.js";

export default function CitizenIssueCard({ issue }) {
    return <Card className="citizen-issue-card">
        <div className="citizen-issue-header">
            <div><p className="issue-reference">#{issue.id} · {issue.category.title}</p><h2>{issue.title}</h2></div>
            <StatusBadge status={issue.status} />
        </div>
        <p>{issue.description}</p>
        <dl className="issue-meta"><div><dt>Location</dt><dd>{issue.location}</dd></div><div><dt>Reported</dt><dd>{issue.dateReported}</dd></div></dl>
        {canEditIssue(issue, sampleCitizen) && <a className="button button-secondary" href={`#/citizen/edit/${issue.id}`}>Edit report</a>}
    </Card>;
}
