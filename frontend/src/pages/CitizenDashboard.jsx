import DashboardLayout from "../components/DashboardLayout.jsx";
import DashboardHeading from "../components/DashboardHeading.jsx";
import DashboardStats from "../components/DashboardStats.jsx";
import RecentReports from "../components/RecentReports.jsx";
import DashboardActivity from "../components/DashboardActivity.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import { sampleIssues } from "../data/sampleIssues.js";
import { sampleHistory } from "../data/sampleHistory.js";
import "../styles/dashboard-heading.css";
import "../styles/dashboard-stats.css";
import "../styles/dashboard-panels.css";

export default function CitizenDashboard() {
    return <DashboardLayout user={sampleCitizen}>
        <DashboardHeading user={sampleCitizen} />
        <DashboardStats issues={sampleIssues} />
        <div className="dashboard-content">
            <RecentReports issues={sampleIssues} />
            <DashboardActivity issues={sampleIssues} history={sampleHistory} />
        </div>
    </DashboardLayout>;
}
