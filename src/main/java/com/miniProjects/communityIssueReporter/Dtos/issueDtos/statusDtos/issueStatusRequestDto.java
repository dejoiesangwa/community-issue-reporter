package com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.validation.constraints.NotBlank;

public record issueStatusRequestDto(
        @NotBlank
        issueStatus status
) {
}
