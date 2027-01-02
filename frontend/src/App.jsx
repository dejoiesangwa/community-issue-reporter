import { useEffect, useState } from "react";
import DesignPreview from "./pages/DesignPreview.jsx";
import LandingPage from "./pages/LandingPage.jsx";
import LoginPage from "./pages/LoginPage.jsx";
import RegisterPage from "./pages/RegisterPage.jsx";
import CitizenDashboard from "./pages/CitizenDashboard.jsx";
import ReportIssuePage from "./pages/ReportIssuePage.jsx";
import { sampleCitizen } from "./data/sampleUsers.js";
import { sampleIssues } from "./data/sampleIssues.js";
import { sampleHistory } from "./data/sampleHistory.js";
import { createIssue, createReportHistory } from "./data/issueData.js";
import "./styles/register.css";

function App() {
    const [route, setRoute] = useState(window.location.hash);
    const [issues, setIssues] = useState(sampleIssues);
    const [history, setHistory] = useState(sampleHistory);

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
        window.location.hash = "#/citizen";
    }

    if (route === "#/login") return <LoginPage />;
    if (route === "#/register") return <RegisterPage />;
    if (route === "#/design") return <DesignPreview />;
    if (route === "#/citizen") return <CitizenDashboard issues={issues} history={history} />;
    if (route === "#/citizen/report") return <ReportIssuePage onCreate={handleCreate} />;
    return <LandingPage />;
}
export default App;
