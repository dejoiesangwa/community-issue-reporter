package com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record issueAssignRequestDto(
        @NotBlank
        @Positive
        long staff_id
) {
}
