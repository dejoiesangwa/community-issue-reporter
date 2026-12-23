package com.miniProjects.communityIssueReporter.Dtos.commentDtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record commentRequestDto(
        @NotBlank
        @Size(min = 10)
        String description
) {
}
