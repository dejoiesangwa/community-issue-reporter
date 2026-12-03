package com.miniProjects.communityIssueReporter.Dtos.login;

import jakarta.validation.constraints.Email;

public record loginRequestDto(
        @Email
        String email,
        String password
) {
}
