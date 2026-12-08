package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class issueService {
    private final UserRepository UserRepository;
    private final issueRepository issueRepository;

    public issueService(UserRepository UserRepository,issueRepository issueRepository) {
        this.UserRepository = UserRepository;
        this.issueRepository = issueRepository;
    }

    public issueCreationResponseDto create(issueCreationRequestDto request) {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        User User = UserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
        issue issue = new issue();
        issue.setTitle(request.title());
        issue.setUser(User);
        issue.setDescription(request.description());
        issue.setLocation(request.location());
        issue.setDateReported(LocalDate.now());
        issue.setStatus(issueStatus.REPORTED);
        issueRepository.save(issue);

        return new issueCreationResponseDto(
                issue.getId(),
                issue.getUser(),
                issue.getTitle(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus()
        );
    }
}
