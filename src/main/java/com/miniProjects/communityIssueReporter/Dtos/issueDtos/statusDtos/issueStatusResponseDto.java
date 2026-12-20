package com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.enums.issueStatus;

import java.time.LocalDate;

public record issueStatusResponseDto(long id,
                                     UserResponseDto User,
                                     String title,
                                     category category,
                                     String description,
                                     String location,
                                     LocalDate dateReported,
                                     issueStatus status,
                                     UserResponseDto staff) {
}
