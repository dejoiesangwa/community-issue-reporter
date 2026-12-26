package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.statusHistoryDtos.statusHistoryResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Entities.statusHistory;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Exceptions.issueNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.Repositories.statusHistoryRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import com.miniProjects.communityIssueReporter.enums.role;
import jakarta.transaction.Transactional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class statusHistoryService {
    private final statusHistoryRepository history;

    private final issueRepository issueRepository;
    private final UserRepository UserRepository;

    public statusHistoryService(statusHistoryRepository history,
            issueRepository issueRepository, UserRepository UserRepository) {
        this.history = history;
        this.issueRepository = issueRepository;
        this.UserRepository = UserRepository;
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
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Login required");
        }

        User user = UserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFound("User not found"));

        issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new issueNotFound("Issue not found"));

        boolean owner = issue.getUser().getId() == user.getId();
        boolean assigned = issue.getStaff() != null
                && issue.getStaff().getId() == user.getId();

        if (user.getRole() != role.ADMIN && !owner && !assigned) {
            throw new AccessDeniedException("You cannot view this history");
        }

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
