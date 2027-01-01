import test from "node:test";
import assert from "node:assert/strict";
import { getIssueCounts, getRecentActivity } from "./dashboardData.js";

test("counts reported issues and includes closed issues in resolutions", () => {
    const issues = ["REPORTED", "ASSIGNED", "PROGRESS", "RESOLVED", "CLOSED"].map(status => ({ status }));
    assert.deepEqual(getIssueCounts(issues), { total: 5, inProgress: 1, resolved: 2 });
    assert.deepEqual(getIssueCounts([]), { total: 0, inProgress: 0, resolved: 0 });
});

test("shows the three newest updates for the citizen's issues", () => {
    const issues = [{ id: 2 }];
    const history = [1, 4, 3, 2].map(id => ({ id, issueId: 2, dateUpdated: "2026-12-0" + id }));
    history.push({ id: 5, issueId: 99, dateUpdated: "2026-12-31" });
    assert.deepEqual(getRecentActivity(issues, history).map(entry => entry.id), [4, 3, 2]);
    assert.deepEqual(getRecentActivity([], history), []);
});
