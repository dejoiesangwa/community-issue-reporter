import { useState } from "react";
import TextField from "./TextField.jsx";
import SelectField from "./SelectField.jsx";
import TextArea from "./TextArea.jsx";
import Button from "./Button.jsx";
import FeedbackMessage from "./FeedbackMessage.jsx";
import { sampleCategories } from "../data/sampleCategories.js";
import { validateIssue } from "../data/issueData.js";

export default function IssueForm({ issue, onSave, cancelHref }) {
    const [title, setTitle] = useState(issue?.title || "");
    const [description, setDescription] = useState(issue?.description || "");
    const [location, setLocation] = useState(issue?.location || "");
    const [categoryId, setCategoryId] = useState(issue?.category?.id ?? "");
    const [error, setError] = useState("");
    function handleSubmit(event) {
        event.preventDefault();
        const values = { title, description, location, categoryId };
        const message = validateIssue(values, Boolean(issue));
        setError(message);
        if (message) return;
        try { onSave(values); } catch (failure) { setError(failure.message); }
    }
    return <form className="issue-form" onSubmit={handleSubmit}>
        <TextField id="issue-title" label="Issue title" value={title} onChange={event => setTitle(event.target.value)} placeholder="e.g. Broken streetlight" required />
        {issue ? <div className="form-field"><label>Category</label><p>{issue.category.title}</p></div>
              : <SelectField id="issue-category" label="Category" value={categoryId} onChange={event => setCategoryId(event.target.value)} options={sampleCategories} required />}
        <TextField id="issue-location" label="Location" value={location} onChange={event => setLocation(event.target.value)} placeholder="e.g. Main Road" required />
        <TextArea id="issue-description" label="Description" value={description} onChange={event => setDescription(event.target.value)} placeholder="Describe the issue and why it needs attention." required />
        {error && <FeedbackMessage type="error">{error}</FeedbackMessage>}
        <div className="issue-form-actions">
            <a className="button button-secondary" href={cancelHref}>Cancel</a>
            <Button type="submit">{issue ? "Save changes" : "Submit report"}</Button>
        </div>
    </form>;
}
