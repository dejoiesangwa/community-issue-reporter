export default function DashboardHeading({ user }) {
    return <header className="dashboard-heading">
        <div>
            <p className="dashboard-eyebrow">Citizen portal · Sample data</p>
            <h1>Welcome, {user.firstName}</h1>
            <p>Here is what is happening with your community reports.</p>
        </div>
        <a className="button button-primary" href="#/citizen/report">+ Report an issue</a>
    </header>;
}
