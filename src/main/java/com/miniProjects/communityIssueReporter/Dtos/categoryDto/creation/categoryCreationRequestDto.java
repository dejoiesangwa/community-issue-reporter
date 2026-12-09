package com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record categoryCreationRequestDto(
         @NotBlank(message = "title required")
         @Size(min = 4)
         String title,
         @NotBlank
         @Size(min= 15)
         String description

) {
}
