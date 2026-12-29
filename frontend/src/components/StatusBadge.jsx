const statusLabels = {
    REPORTED: "Reported",
    ASSIGNED: "Assigned",
    PROGRESS: "In progress",
    RESOLVED: "Resolved",
    CLOSED: "Closed"
};

function StatusBadge({ status }) {
    return (
        <span className={`status-badge status-badge-${status.toLowerCase()}`}>
            {statusLabels[status] || status}
        </span>
    );
}

export default StatusBadge;
