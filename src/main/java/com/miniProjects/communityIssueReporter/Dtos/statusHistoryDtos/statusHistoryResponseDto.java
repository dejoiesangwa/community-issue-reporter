package com.miniProjects.communityIssueReporter.Dtos.statusHistoryDtos;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import java.time.LocalDateTime;

public record statusHistoryResponseDto(
        long id,
        long issueId,
        issueStatus oldStatus,
        issueStatus newStatus,
        long changedById,
        String changedBy,
        LocalDateTime dateUpdated,
        String resolution
) {
}
