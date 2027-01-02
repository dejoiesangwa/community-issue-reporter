import test from "node:test";
import assert from "node:assert/strict";
import { createIssue, createReportHistory, validateIssue, filterIssues, editIssue, canEditIssue } from "./issueData.js";
import { sampleCitizen } from "./sampleUsers.js";

const values = { title: "Broken streetlight", description: "It does not light the pavement.", location: "Main Road", categoryId: "2" };

test("creates a reported issue and its initial status history", () => {
    const date = new Date("2027-01-02T10:00:00Z");
    const issue = createIssue(values, [{ id: 4 }], sampleCitizen, date);
    assert.equal(issue.id, 5);
    assert.equal(issue.status, "REPORTED");
    assert.equal(issue.category.id, 2);
    assert.equal(issue.staff, null);
    assert.equal(issue.dateReported, "2027-01-02");
    const entry = createReportHistory(issue, [{ id: 6 }], sampleCitizen, date);
    assert.equal(entry.id, 7);
    assert.equal(entry.issueId, 5);
    assert.equal(entry.oldStatus, null);
    assert.equal(entry.newStatus, "REPORTED");
});

test("rejects invalid titles, descriptions, locations and categories", () => {
    for (const invalid of [{ title: "   " }, { description: "short" }, { location: "ab" }, { categoryId: "99" }]) {
        assert.notEqual(validateIssue({ ...values, ...invalid }), "");
    }
    assert.equal(validateIssue(values), "");
});

test("matches search, status and category together", () => {
    const first = createIssue(values, [], sampleCitizen);
    const second = { ...first, id: 2, title: "Waste", description: "Overflowing waste collection point", status: "ASSIGNED" };
    assert.deepEqual(filterIssues([first, second], "  STREETLIGHT ", "REPORTED", "2"), [first]);
    assert.deepEqual(filterIssues([first, second], "missing"), []);
});

test("edits only owned reported issues and preserves category and status", () => {
    const issue = createIssue(values, [], sampleCitizen);
    const changed = editIssue(issue, { ...values, title: "Updated streetlight", categoryId: "3" }, sampleCitizen);
    assert.equal(changed.title, "Updated streetlight");
    assert.equal(changed.category.id, 2);
    assert.equal(changed.status, "REPORTED");
    assert.equal(canEditIssue({ ...issue, status: "ASSIGNED" }, sampleCitizen), false);
    assert.throws(() => editIssue({ ...issue, status: "ASSIGNED" }, values, sampleCitizen));
    assert.throws(() => editIssue(issue, values, { id: 99 }));
    assert.throws(() => editIssue(issue, { ...values, location: "abc" }, sampleCitizen));
});
