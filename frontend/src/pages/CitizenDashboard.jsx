import DashboardLayout from "../components/DashboardLayout.jsx";
import DashboardHeading from "../components/DashboardHeading.jsx";
import DashboardStats from "../components/DashboardStats.jsx";
import RecentReports from "../components/RecentReports.jsx";
import DashboardActivity from "../components/DashboardActivity.jsx";
import { sampleCitizen } from "../data/sampleUsers.js";
import "../styles/dashboard-heading.css";
import "../styles/dashboard-stats.css";
import "../styles/dashboard-panels.css";

export default function CitizenDashboard({ issues, history }) {
    return <DashboardLayout user={sampleCitizen}>
        <DashboardHeading user={sampleCitizen} />
        <DashboardStats issues={issues} />
        <div className="dashboard-content">
            <RecentReports issues={issues} />
            <DashboardActivity issues={issues} history={history} />
        </div>
    </DashboardLayout>;
}
