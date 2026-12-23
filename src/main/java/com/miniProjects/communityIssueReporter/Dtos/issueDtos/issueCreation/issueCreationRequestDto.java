package com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record issueCreationRequestDto(
        @NotBlank
        @Size(min = 4)
        String title,
        @NotBlank
        @Size(min = 10)
        String description,
        @NotBlank
        @Size(min = 3)
        String location,
        @Positive(message = "Category ID must be positive")
        long categoryId

) {
}
