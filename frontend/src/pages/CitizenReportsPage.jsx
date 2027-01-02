import { useState } from "react";
import DashboardLayout from "../components/DashboardLayout.jsx";
import IssueFilters from "../components/IssueFilters.jsx";
import CitizenIssueCard from "../components/CitizenIssueCard.jsx";
import Card from "../components/Card.jsx";
import FeedbackMessage from "../components/FeedbackMessage.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import { filterIssues } from "../data/issueData.js";
import "../styles/citizen-reports.css";

export default function CitizenReportsPage({ issues, message }) {
    const [search, setSearch] = useState("");
    const [status, setStatus] = useState("");
    const [category, setCategory] = useState("");
    const filtered = filterIssues(issues, search, status, category);
    function reset() { setSearch(""); setStatus(""); setCategory(""); }
    return <DashboardLayout user={sampleCitizen} activePage="reports">
        <header className="dashboard-heading"><div><h1>My reports</h1><p>Find and manage the reports you have submitted.</p></div><a className="button button-primary" href="#/citizen/report">+ Report an issue</a></header>
        {message && <div className="report-feedback"><FeedbackMessage type="success">{message}</FeedbackMessage></div>}
        <Card className="issue-filter-card"><IssueFilters search={search} setSearch={setSearch} status={status} setStatus={setStatus} category={category} setCategory={setCategory} onReset={reset} /></Card>
        <p className="report-count">{filtered.length} {filtered.length === 1 ? "report" : "reports"}</p>
        <div className="citizen-issue-list">
            {filtered.length ? filtered.map(issue => <CitizenIssueCard key={issue.id} issue={issue} />) : <Card className="citizen-issue-card"><h2>No matching reports</h2><p>Try a different search or clear your filters.</p></Card>}
        </div>
    </DashboardLayout>;
}
