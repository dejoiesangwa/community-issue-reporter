package com.miniProjects.communityIssueReporter.Dtos.issueDtos;

public record issueCreationRequestDto(
        String title,
        String description,
        String location
) {
}
