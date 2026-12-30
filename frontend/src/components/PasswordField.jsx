import { useState } from "react";

export default function PasswordField({ id, value, onChange, label = "Password" }) {
    const [visible, setVisible] = useState(false);
    return <div className="form-field">
        <label htmlFor={id}>{label}</label>
        <div className="password-input">
            <input id={id} type={visible ? "text" : "password"} value={value} onChange={onChange} required />
            <button type="button" aria-label={visible ? "Hide password" : "Show password"} onClick={() => setVisible(!visible)}>{visible ? "Hide" : "Show"}</button>
        </div>
    </div>;
}
