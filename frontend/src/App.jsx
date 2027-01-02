import { useEffect, useState } from "react";
import DesignPreview from "./pages/DesignPreview.jsx";
import LandingPage from "./pages/LandingPage.jsx";
import LoginPage from "./pages/LoginPage.jsx";
import RegisterPage from "./pages/RegisterPage.jsx";
import CitizenDashboard from "./pages/CitizenDashboard.jsx";
import ReportIssuePage from "./pages/ReportIssuePage.jsx";
import CitizenReportsPage from "./pages/CitizenReportsPage.jsx";
import EditIssuePage from "./pages/EditIssuePage.jsx";
import { sampleCitizen } from "./data/sampleUsers.js";
import { sampleIssues } from "./data/sampleIssues.js";
import { sampleHistory } from "./data/sampleHistory.js";
import { createIssue, createReportHistory, editIssue } from "./data/issueData.js";
import "./styles/register.css";

function App() {
    const [route, setRoute] = useState(window.location.hash);
    const [issues, setIssues] = useState(sampleIssues);
    const [history, setHistory] = useState(sampleHistory);
    const [message, setMessage] = useState("");

    useEffect(() => {
        function handleRoute() {
            setRoute(window.location.hash);
            if (window.location.hash.startsWith("#/")) window.scrollTo(0, 0);
        }
        window.addEventListener("hashchange", handleRoute);
        return () => window.removeEventListener("hashchange", handleRoute);
    }, []);

    function handleCreate(values) {
        const issue = createIssue(values, issues, sampleCitizen);
        const entry = createReportHistory(issue, history, sampleCitizen);
        setIssues(previous => [issue, ...previous]);
        setHistory(previous => [entry, ...previous]);
        setMessage("Report added to the sample issue list.");
        window.location.hash = "#/citizen/reports";
    }

    function handleEdit(id, values) {
        const issue = issues.find(item => item.id === id);
        const updated = editIssue(issue, values, sampleCitizen);
        setIssues(previous => previous.map(item => item.id === id ? updated : item));
        setMessage("Report updated in the sample issue list.");
        window.location.hash = "#/citizen/reports";
    }

    if (route === "#/citizen/reports") return <CitizenReportsPage issues={issues} message={message} />;
    if (route.startsWith("#/citizen/edit/")) {
        const id = Number(route.split("/").at(-1));
        return <EditIssuePage issue={issues.find(item => item.id === id)} onEdit={handleEdit} />;
    }
    if (route === "#/login") return <LoginPage />;
    if (route === "#/register") return <RegisterPage />;
    if (route === "#/design") return <DesignPreview />;
    if (route === "#/citizen") return <CitizenDashboard issues={issues} history={history} />;
    if (route === "#/citizen/report") return <ReportIssuePage onCreate={handleCreate} />;
    return <LandingPage />;
}
export default App;
