package com.miniProjects.communityIssueReporter.Dtos.issueDtos;

import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.enums.issueStatus;

import java.time.LocalDate;

public record issueCreationResponseDto(
        long id,
        User User,
        String title,
        String description,
        String location,
        LocalDate dateReported,
        issueStatus status
) {
}
