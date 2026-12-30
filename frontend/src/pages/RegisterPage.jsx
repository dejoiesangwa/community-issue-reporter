import { useState } from "react";
import AuthLayout from "../components/AuthLayout.jsx";
import TextField from "../components/TextField.jsx";
import PasswordField from "../components/PasswordField.jsx";
import Button from "../components/Button.jsx";
import FeedbackMessage from "../components/FeedbackMessage.jsx";
import "../styles/auth.css";
import "../styles/password.css";

export default function RegisterPage() {
    const [firstName, setFirstName] = useState("");
    const [lastName, setLastName] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");
    function handleSubmit(event) {
        event.preventDefault();
        setMessage("");
        setError("");
        if (!firstName.trim() || !lastName.trim() || password.length < 8 || password.length > 72) {
            setError("Enter your names and a password of 8 to 72 characters.");
            return;
        }
        setMessage("Registration form ready. Account creation will be connected to Spring Boot later.");
    }
    return <AuthLayout title="Create an account" description="Register as a citizen to report community issues." heading="One account. A clearer path to action." introduction="Report local issues, track every status change and keep your reports in one place.">
        <form className="auth-form" onSubmit={handleSubmit}>
            <div className="name-fields">
                <TextField id="first-name" label="First name" value={firstName} onChange={event => setFirstName(event.target.value)} required />
                <TextField id="last-name" label="Last name" value={lastName} onChange={event => setLastName(event.target.value)} required />
            </div>
            <TextField id="register-email" label="Email address" type="email" value={email} onChange={event => setEmail(event.target.value)} required />
            <PasswordField id="register-password" value={password} onChange={event => setPassword(event.target.value)} />
            <small>Use 8 to 72 characters.</small>
            <Button type="submit">Create citizen account</Button>
            {error && <FeedbackMessage type="error">{error}</FeedbackMessage>}
            {message && <FeedbackMessage type="success">{message}</FeedbackMessage>}
        </form>
        <p className="auth-switch">Already registered? <a href="#/login">Sign in</a></p>
    </AuthLayout>;
}
