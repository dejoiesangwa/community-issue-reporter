const steps = [
    { status: "REPORTED", label: "Reported" },
    { status: "ASSIGNED", label: "Assigned" },
    { status: "PROGRESS", label: "In progress" },
    { status: "RESOLVED", label: "Resolved" },
    { status: "CLOSED", label: "Closed" }
];

function StatusProgress({ status }) {
    const currentIndex = steps.findIndex(step => step.status === status);

    return (
        <ol className="status-progress" aria-label="Issue progress">
            {steps.map((step, index) => (
                <li
                    key={step.status}
                    className={index < currentIndex ? "complete" : index === currentIndex ? "current" : ""}
                    aria-current={index === currentIndex ? "step" : undefined}
                >
                    <span className="progress-dot" aria-hidden="true"></span>
                    <span>{step.label}</span>
                </li>
            ))}
        </ol>
    );
}

export default StatusProgress;
