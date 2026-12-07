package com.miniProjects.communityIssueReporter.Dtos.login;

import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;

public record loginResponseDto(
        String token,
        String tokenType,
        UserResponseDto user
) {
}
