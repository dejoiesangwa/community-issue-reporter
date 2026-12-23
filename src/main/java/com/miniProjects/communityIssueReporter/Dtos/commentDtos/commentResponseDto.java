package com.miniProjects.communityIssueReporter.Dtos.commentDtos;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;

import java.time.LocalDate;

public record commentResponseDto(
         long id,
         issueCreationResponseDto issue,
         String description,
         UserResponseDto commenter,
         LocalDate commentDate
) {
}
