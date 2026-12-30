import { useState } from "react";
import AuthLayout from "../components/AuthLayout.jsx";
import TextField from "../components/TextField.jsx";
import PasswordField from "../components/PasswordField.jsx";
import Button from "../components/Button.jsx";
import FeedbackMessage from "../components/FeedbackMessage.jsx";
import "../styles/auth.css";
import "../styles/password.css";

export default function LoginPage() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [message, setMessage] = useState("");
    function handleSubmit(event) {
        event.preventDefault();
        setMessage("Login form ready. Account authentication will be connected to Spring Boot later.");
    }
    return <AuthLayout title="Sign in" description="Enter the details linked to your account." heading="Keep your community moving forward." introduction="Sign in to follow your reports, manage assigned work, or coordinate your team.">
        <form className="auth-form" onSubmit={handleSubmit}>
            <TextField id="login-email" label="Email address" type="email" value={email} onChange={event => setEmail(event.target.value)} required />
            <PasswordField id="login-password" value={password} onChange={event => setPassword(event.target.value)} />
            <Button type="submit">Sign in</Button>
            {message && <FeedbackMessage type="success">{message}</FeedbackMessage>}
        </form>
        <p className="auth-switch">New to CommunityPulse? <a href="#/register">Create an account</a></p>
    </AuthLayout>;
}
