package com.miniProjects.communityIssueReporter.Dtos.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record loginRequestDto(
        @Email
        @NotBlank
        String email,
        @NotBlank
        @Size(min = 4)
        String password
) {
}
