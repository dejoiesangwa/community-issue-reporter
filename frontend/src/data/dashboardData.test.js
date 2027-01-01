import test from "node:test";
import assert from "node:assert/strict";
import { getIssueCounts, getRecentActivity } from "./dashboardData.js";

test("counts reported issues and includes closed issues in resolutions", () => {
    const issues = ["REPORTED", "ASSIGNED", "PROGRESS", "RESOLVED", "CLOSED"].map(status => ({ status }));
    assert.deepEqual(getIssueCounts(issues), { total: 5, inProgress: 1, resolved: 2 });
    assert.deepEqual(getIssueCounts([]), { total: 0, inProgress: 0, resolved: 0 });
});
