import Brand from "./Brand.jsx";

export default function PublicFooter() {
    return <footer className="public-footer">
        <a href="#/" className="brand-link"><Brand /></a>
        <div><a href="#how-it-works">How it works</a><a href="#/login">Sign in</a><a href="#/citizen">Citizen dashboard preview</a><a href="#/design">Design preview</a></div>
        <small>CommunityPulse</small>
    </footer>;
}
