package com.miniProjects.communityIssueReporter.Dtos.commentDtos;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.issue;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

public record commentResponseDto(
         long id,
         issueCreationResponseDto issue,
         String description,
         UserResponseDto commenter,
         LocalDate commentDate
) {
}
