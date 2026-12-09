package com.miniProjects.communityIssueReporter.Dtos.issueDtos;

import jakarta.validation.constraints.NotNull;

public record issueCreationRequestDto(
        String title,
        String description,
        String location,
        @NotNull
        long categoryId

) {
}
