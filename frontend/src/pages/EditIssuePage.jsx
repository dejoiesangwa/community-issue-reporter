import DashboardLayout from "../components/DashboardLayout.jsx";
import Card from "../components/Card.jsx";
import IssueForm from "../components/IssueForm.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import { canEditIssue } from "../data/issueData.js";
import "../styles/issue-form.css";

export default function EditIssuePage({ issue, onEdit }) {
    return <DashboardLayout user={sampleCitizen} activePage="reports">
        <div className="issue-form-page">
            <a href="#/citizen/reports" className="text-link">← Back to my reports</a>
            <h1>Edit report</h1>
            <Card className="issue-form-card">
                {issue && canEditIssue(issue, sampleCitizen) ? <>
                    <h2>Report #{issue.id}</h2><p>Update the title, description or location before assignment.</p>
                    <IssueForm key={issue.id} issue={issue} onSave={values => onEdit(issue.id, values)} cancelHref="#/citizen/reports" />
                </> : <><h2>Report unavailable for editing</h2><p>You can edit your own reports while their status is Reported.</p></>}
            </Card>
        </div>
    </DashboardLayout>;
}
