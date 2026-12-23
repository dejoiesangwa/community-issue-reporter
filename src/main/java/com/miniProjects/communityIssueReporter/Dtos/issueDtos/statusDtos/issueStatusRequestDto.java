package com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record issueStatusRequestDto(
        @NotNull
        issueStatus status
) {
}
