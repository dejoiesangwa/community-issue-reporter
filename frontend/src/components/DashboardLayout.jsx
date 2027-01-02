import DashboardSidebar from "./DashboardSidebar.jsx";
import "../styles/dashboard.css";
import "../styles/dashboard-responsive.css";

export default function DashboardLayout({ user, children, activePage = "overview" }) {
    return (
        <div className="dashboard-shell">
            <DashboardSidebar user={user} activePage={activePage} />
            <main className="dashboard-main">{children}</main>
        </div>
    );
}
