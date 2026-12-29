function FeedbackMessage({ type, children }) {
    return (
        <p className={`feedback-message feedback-${type}`} role={type === "error" ? "alert" : "status"}>{children}</p>
    );
}

export default FeedbackMessage;
