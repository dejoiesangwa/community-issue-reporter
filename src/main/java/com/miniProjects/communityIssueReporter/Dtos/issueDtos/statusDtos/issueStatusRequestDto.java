package com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record issueStatusRequestDto(
        @NotNull issueStatus status,
        @Size(max = 255) String resolution
) {
}
