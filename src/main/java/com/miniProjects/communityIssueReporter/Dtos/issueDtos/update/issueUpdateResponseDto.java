package com.miniProjects.communityIssueReporter.Dtos.issueDtos.update;

import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.enums.issueStatus;

import java.time.LocalDate;

public record issueUpdateResponseDto(
        long id,
        User User,
        String title,
        category category,
        String description,
        String location,
        LocalDate dateReported,
        issueStatus status
) {
}
