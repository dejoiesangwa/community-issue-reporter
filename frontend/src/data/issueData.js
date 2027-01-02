import { sampleCategories } from "./sampleCategories.js";

export function validateIssue(values, editing = false) {
    if (values.title.trim().length < 4) return "Enter a title of at least 4 characters.";
    if (values.description.trim().length < 10) return "Enter a description of at least 10 characters.";
    if (values.location.trim().length < (editing ? 4 : 3)) return "Enter a more specific location.";
    if (!editing && !sampleCategories.some(category => category.id === Number(values.categoryId))) {
        return "Select a valid category.";
    }
    return "";
}

export function createIssue(values, issues, user, date = new Date()) {
    const error = validateIssue(values);
    if (error) throw new Error(error);
    return {
        id: Math.max(0, ...issues.map(issue => issue.id)) + 1,
        User: user,
        title: values.title.trim(),
        description: values.description.trim(),
        location: values.location.trim(),
        category: sampleCategories.find(category => category.id === Number(values.categoryId)),
        dateReported: date.toISOString().slice(0, 10),
        status: "REPORTED",
        staff: null
    };
}

export function createReportHistory(issue, history, user, date = new Date()) {
    return {
        id: Math.max(0, ...history.map(entry => entry.id)) + 1,
        issueId: issue.id,
        oldStatus: null,
        newStatus: "REPORTED",
        changedById: user.id,
        changedBy: user.firstName + " " + user.lastName,
        dateUpdated: date.toISOString(),
        resolution: null
    };
}

export function filterIssues(issues, search = "", status = "", categoryId = "") {
    const query = search.trim().toLowerCase();
    return issues.filter(issue => {
        const matchesSearch = [issue.title, issue.description, issue.location, issue.category.title]
            .some(value => value.toLowerCase().includes(query));
        return matchesSearch && (!status || issue.status === status)
            && (!categoryId || issue.category.id === Number(categoryId));
    });
}

export function canEditIssue(issue, user) {
    return issue.status === "REPORTED" && issue.User.id === user.id;
}

export function editIssue(issue, values, user) {
    if (!canEditIssue(issue, user)) throw new Error("Only your reported issues can be edited.");
    const error = validateIssue(values, true);
    if (error) throw new Error(error);
    return { ...issue, title: values.title.trim(), description: values.description.trim(), location: values.location.trim() };
}
