package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.statusHistoryDtos.statusHistoryResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Entities.statusHistory;
import com.miniProjects.communityIssueReporter.Exceptions.issueNotFound;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.Repositories.statusHistoryRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class statusHistoryService {
    private final statusHistoryRepository history;

    private final issueRepository issueRepository;
    private final issueAccessService issueAccessService;

    public statusHistoryService(statusHistoryRepository history,
            issueRepository issueRepository, issueAccessService issueAccessService) {
        this.history = history;
        this.issueRepository = issueRepository;
        this.issueAccessService = issueAccessService;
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
    public List<statusHistoryResponseDto> getHistory(long id) {
        User user = issueAccessService.currentUser();
        issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new issueNotFound("Issue not found"));
        issueAccessService.checkAccess(issue, user);

        return history.findByIssue_IdOrderByDateUpdatedAscIdAsc(id)
                .stream()
                .map(entry -> new statusHistoryResponseDto(
                        entry.getId(),
                        entry.getIssue().getId(),
                        entry.getOldStatus(),
                        entry.getNewStatus(),
                        entry.getChangedBy().getId(),
                        entry.getChangedBy().getFirstName() + " "
                                + entry.getChangedBy().getLastName(),
                        entry.getDateUpdated(),
                        entry.getResolution()
                )).toList();
    }
}
