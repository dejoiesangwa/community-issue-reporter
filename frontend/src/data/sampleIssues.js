import { sampleCitizen, sampleStaff } from "./sampleUsers.js";
import { sampleCategories } from "./sampleCategories.js";

export const sampleIssues = [
    { id: 248, User: sampleCitizen, title: "Large pothole near school entrance", category: sampleCategories[0], description: "A pothole is blocking part of the school entrance.", location: "Main Road", dateReported: "2026-12-29", status: "PROGRESS", staff: sampleStaff },
    { id: 231, User: sampleCitizen, title: "Broken streetlight on KN 5 Road", category: sampleCategories[1], description: "The streetlight no longer lights the pavement.", location: "KN 5 Road", dateReported: "2026-12-28", status: "RESOLVED", staff: sampleStaff },
    { id: 217, User: sampleCitizen, title: "Overflowing waste collection point", category: sampleCategories[2], description: "Waste bins are overflowing near the market.", location: "Market Road", dateReported: "2026-12-27", status: "ASSIGNED", staff: sampleStaff }
];
