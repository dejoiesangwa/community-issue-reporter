import Brand from "./Brand.jsx";
import Card from "./Card.jsx";

export default function AuthLayout({ title, description, heading, introduction, children }) {
    return <main className="auth-page">
        <a className="back-home" href="#/">← Back to home</a>
        <div className="auth-layout">
            <div className="auth-intro"><h1>{heading}</h1><p>{introduction}</p></div>
            <Card className="auth-card">
                <div className="auth-heading"><Brand /><h2>{title}</h2><p>{description}</p></div>
                {children}
            </Card>
        </div>
    </main>;
}
