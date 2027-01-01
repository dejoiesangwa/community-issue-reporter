import DashboardSidebar from "./DashboardSidebar.jsx";
import "../styles/dashboard.css";
import "../styles/dashboard-responsive.css";

export default function DashboardLayout({ user, children }) {
    return (
        <div className="dashboard-shell">
            <DashboardSidebar user={user} />
            <main className="dashboard-main">{children}</main>
        </div>
    );
}
