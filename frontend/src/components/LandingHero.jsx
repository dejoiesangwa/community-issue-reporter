import IssueExample from "./IssueExample.jsx";

export default function LandingHero() {
    return <section className="landing-hero">
        <div>
            <h1>Your voice can make your <span>community better.</span></h1>
            <p>Report local issues, follow their progress, and help public-service teams resolve what matters.</p>
            <div className="hero-actions"><a href="#/register" className="button button-primary">Report an issue →</a><a href="#/login" className="button button-secondary">Track my reports</a></div>
        </div>
        <IssueExample />
    </section>;
}
