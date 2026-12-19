package com.miniProjects.communityIssueReporter.Dtos.issueDtos.update;

public record issueUpdateRequestDto(
        String title,
        String description,
        String location
) {
}
