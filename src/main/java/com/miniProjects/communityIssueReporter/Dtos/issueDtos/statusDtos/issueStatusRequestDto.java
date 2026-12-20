package com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;

public record issueStatusRequestDto(
        issueStatus status
) {
}
