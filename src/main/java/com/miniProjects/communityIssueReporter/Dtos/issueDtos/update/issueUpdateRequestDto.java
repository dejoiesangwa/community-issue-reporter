package com.miniProjects.communityIssueReporter.Dtos.issueDtos.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record issueUpdateRequestDto(
        @NotBlank
        @Size(min = 4)
        String title,
        @NotBlank
        @Size(min = 10)
        String description,
        @NotBlank
        @Size(min = 4)
        String location
) {
}
