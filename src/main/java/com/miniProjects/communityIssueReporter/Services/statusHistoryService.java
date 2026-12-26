package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Entities.statusHistory;
import com.miniProjects.communityIssueReporter.Repositories.statusHistoryRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class statusHistoryService {
    private final statusHistoryRepository history;

    public statusHistoryService(statusHistoryRepository history) {
        this.history = history;
    }

    public void record(issue issue, issueStatus oldStatus,
            issueStatus newStatus, User changedBy, String resolution) {
        statusHistory entry = new statusHistory(issue, oldStatus,
                newStatus, changedBy, LocalDateTime.now(), resolution);
        history.save(entry);
    }

    public boolean hasResolution(long id) {
        return history.existsByIssue_IdAndResolutionIsNotNull(id);
    }

    public void deleteForIssue(long id) {
        history.deleteByIssue_Id(id);
    }
}
