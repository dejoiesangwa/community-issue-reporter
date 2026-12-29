import { useState } from "react";
import "../styles/preview.css";
import FeedbackMessage from "../components/FeedbackMessage.jsx";
import StatusProgress from "../components/StatusProgress.jsx";
import StatusBadge from "../components/StatusBadge.jsx";
import TextArea from "../components/TextArea.jsx";
import SelectField from "../components/SelectField.jsx";
import TextField from "../components/TextField.jsx";
import Card from "../components/Card.jsx";
import Button from "../components/Button.jsx";
import Brand from "../components/Brand.jsx";

function DesignPreview() {
    const [title, setTitle] = useState("");
    const [category, setCategory] = useState("");
    const [description, setDescription] = useState("");
    const [location, setLocation] = useState("");
    const [message, setMessage] = useState(null);
    const [buttonMessage, setButtonMessage] = useState("");

    function handleSubmit(event) {
        event.preventDefault();
        if (!title.trim() || !category || !description.trim() || !location.trim()) {
            setMessage({ type: "error", text: "Please fill in the title, category, description and location." });
            return;
        }
        setMessage({ type: "success", text: "Form preview submitted. No report has been saved." });
    }

    function resetForm() {
        setTitle("");
        setCategory("");
        setDescription("");
        setLocation("");
        setMessage(null);
    }
    return (
        <div className="preview-page">
            <header className="preview-header">
                <Brand />
                <span className="preview-label">Design preview</span>
            </header>

            <main className="preview-main">
                <section className="preview-intro">
                    <div>
                        <p className="preview-kicker">COMMUNITYPULSE</p>
                        <h1>Building a clearer way to report local issues.</h1>
                        <p>Our shared colors, components and styles for the upcoming website.</p>
                    </div>
                    <div className="palette" aria-label="CommunityPulse main colors">
                        <div><span className="swatch swatch-blue"></span><span>Primary</span></div>
                        <div><span className="swatch swatch-navy"></span><span>Navy</span></div>
                        <div><span className="swatch swatch-light"></span><span>Canvas</span></div>
                    </div>
                </section>
                <div className="preview-grid">
                    <Card className="preview-section">
                        <h2>Buttons</h2>
                        <p>Primary and secondary actions share a consistent style.</p>
                        <div className="preview-row">
                            <Button onClick={() => setButtonMessage("Primary button clicked.")}>Primary action</Button>
                            <Button variant="secondary" onClick={() => setButtonMessage("Secondary button clicked.")}>Secondary action</Button>
                            <Button disabled>Disabled</Button>
                        </div>
                        {buttonMessage && <p className="button-feedback" role="status">{buttonMessage}</p>}
                    </Card>
                    <Card className="preview-section">
                        <h2>Report form</h2>
                        <p>Preview the fields that citizens will use to describe a local issue.</p>
                        <form className="form-stack" onSubmit={handleSubmit}>
                            <TextField
                                id="issue-title"
                                label="Issue title"
                                value={title}
                                onChange={event => setTitle(event.target.value)}
                                placeholder="e.g. Broken streetlight"
                            />
                            <SelectField
                                id="issue-category"
                                label="Category"
                                value={category}
                                onChange={event => setCategory(event.target.value)}
                                options={[
                                    { id: 1, title: "Roads and infrastructure" },
                                    { id: 2, title: "Public lighting" },
                                    { id: 3, title: "Waste management" }
                                ]}
                            />
                            <TextArea
                                id="issue-description"
                                label="Description"
                                value={description}
                                onChange={event => setDescription(event.target.value)}
                                placeholder="Explain what happened and where."
                            />
                            <TextField
                                id="issue-location"
                                label="Location"
                                value={location}
                                onChange={event => setLocation(event.target.value)}
                                placeholder="e.g. Main Street"
                            />
                            <div className="preview-row">
                                <Button type="submit">Preview submission</Button>
                                <Button variant="secondary" onClick={resetForm}>Reset</Button>
                            </div>
                            {message && <FeedbackMessage type={message.type}>{message.text}</FeedbackMessage>}
                        </form>
                    </Card>
                    <Card className="preview-section">
                        <h2>Issue status</h2>
                        <p>Status colors match the five values used by Spring Boot.</p>
                        <div className="preview-row">
                            <StatusBadge status="REPORTED" />
                            <StatusBadge status="ASSIGNED" />
                            <StatusBadge status="PROGRESS" />
                            <StatusBadge status="RESOLVED" />
                            <StatusBadge status="CLOSED" />
                        </div>
                        <div className="progress-example">
                            <h3>Broken streetlight</h3>
                            <StatusProgress status="PROGRESS" />
                        </div>
                    </Card>
                    <Card className="preview-section">
                        <h2>Feedback messages</h2>
                        <p>Show clear confirmation or useful error information.</p>
                        <div className="form-stack">
                            <FeedbackMessage type="success">Your report was submitted successfully.</FeedbackMessage>
                            <FeedbackMessage type="error">Please complete the required fields.</FeedbackMessage>
                        </div>
                    </Card>
                    {/* Shared components are rendered here as we build them. */}
                </div>
            </main>
        </div>
    );
}

export default DesignPreview;
