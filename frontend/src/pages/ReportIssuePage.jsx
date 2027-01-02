import DashboardLayout from "../components/DashboardLayout.jsx";
import Card from "../components/Card.jsx";
import IssueForm from "../components/IssueForm.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import "../styles/issue-form.css";

export default function ReportIssuePage({ onCreate }) {
    return <DashboardLayout user={sampleCitizen} activePage="report">
        <div className="issue-form-page">
            <a href="#/citizen" className="text-link">← Back to overview</a>
            <h1>Report a community issue</h1>
            <p>Give the service team enough information to understand the problem.</p>
            <Card className="issue-form-card">
                <h2>Issue details</h2>
                <p>New reports start as Reported. This preview uses sample data.</p>
                <IssueForm onSave={onCreate} cancelHref="#/citizen" />
            </Card>
        </div>
    </DashboardLayout>;
}
