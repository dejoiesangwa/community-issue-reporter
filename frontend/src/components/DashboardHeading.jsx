import Button from "./Button.jsx";

export default function DashboardHeading({ user }) {
    return <header className="dashboard-heading">
        <div>
            <p className="dashboard-eyebrow">Citizen portal · Sample data</p>
            <h1>Welcome, {user.firstName}</h1>
            <p>Here is what is happening with your community reports.</p>
        </div>
        <div><Button disabled>+ Report an issue</Button><small className="dashboard-next">Report form coming next</small></div>
    </header>;
}
