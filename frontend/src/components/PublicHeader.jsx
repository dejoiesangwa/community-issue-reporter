import Brand from "./Brand.jsx";

export default function PublicHeader() {
    return <header className="public-header">
        <a className="brand-link" href="#/"><Brand /></a>
        <nav aria-label="Main navigation"><a href="#how-it-works">How it works</a><a href="#about">About</a></nav>
        <div className="public-actions"><a className="text-link" href="#/login">Sign in</a><a className="button button-primary" href="#/register">Report an issue</a></div>
    </header>;
}
