package com.miniProjects.communityIssueReporter.Dtos.login;

import jakarta.validation.constraints.Email;

public record UserLoginRequestDto(
        @Email
        String email,
        String password
) {
}
