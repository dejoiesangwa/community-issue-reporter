export function getIssueCounts(issues) {
    return {
        total: issues.length,
        inProgress: issues.filter(issue => issue.status === "PROGRESS").length,
        resolved: issues.filter(issue => issue.status === "RESOLVED" || issue.status === "CLOSED").length
    };
}

export function getRecentActivity(issues, history) {
    return history
        .filter(entry => issues.some(issue => issue.id === entry.issueId))
        .sort((first, second) => second.dateUpdated.localeCompare(first.dateUpdated))
        .slice(0, 3);
}
