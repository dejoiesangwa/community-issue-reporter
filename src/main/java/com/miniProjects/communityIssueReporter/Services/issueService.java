package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyExists;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class issueService {
    private final UserRepository UserRepository;
    private final categoryRepository categoryRepository;
    private final issueRepository issueRepository;

    public issueService(UserRepository UserRepository,categoryRepository categoryRepository,issueRepository issueRepository) {
        this.UserRepository = UserRepository;
        this.categoryRepository = categoryRepository;
        this.issueRepository = issueRepository;
    }

    public issueCreationResponseDto create(issueCreationRequestDto request) {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new categoryAlreadyExists("category not found"));
        User User = UserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
        issue issue = new issue();
        issue.setTitle(request.title());
        issue.setUser(User);
        issue.setCategory(category);
        issue.setDescription(request.description());
        issue.setLocation(request.location());
        issue.setDateReported(LocalDate.now());
        issue.setStatus(issueStatus.REPORTED);
        issue savedIssue = issueRepository.save(issue);

        return new issueCreationResponseDto(
                savedIssue.getId(),
                savedIssue.getUser(),
                savedIssue.getTitle(),
                savedIssue.getCategory(),
                savedIssue.getDescription(),
                savedIssue.getLocation(),
                savedIssue.getDateReported(),
                savedIssue.getStatus()
        );
    }
    public List<issue> getAllIssues(){
        return issueRepository.findAll();
    }
}
