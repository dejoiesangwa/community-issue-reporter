import Brand from "./Brand.jsx";

export default function DashboardSidebar({ user, activePage }) {
    return (
        <aside className="dashboard-sidebar">
            <a className="dashboard-brand" href="#/"><Brand /></a>
            <nav aria-label="Citizen navigation">
                <a href="#/citizen" aria-current={activePage === "overview" ? "page" : undefined}>Overview</a>
                <a href="#/citizen/report" aria-current={activePage === "report" ? "page" : undefined}>Report issue</a>
                <button type="button" disabled>My reports <small>Coming next</small></button>
            </nav>
            <div className="dashboard-sidebar-bottom">
                <p className="sidebar-help">Report issues with a clear description and location.</p>
                <div className="sidebar-profile">
                    <span className="sidebar-avatar">{user.firstName[0]}{user.lastName[0]}</span>
                    <div><strong>{user.firstName} {user.lastName}</strong><small>Citizen preview</small></div>
                </div>
                <a className="sidebar-home" href="#/">Back to home</a>
            </div>
        </aside>
    );
}
