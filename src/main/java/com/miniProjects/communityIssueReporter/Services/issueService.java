package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyExists;
import com.miniProjects.communityIssueReporter.Exceptions.issueNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import static java.util.Arrays.stream;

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
    public List<issueCreationResponseDto> getAllIssues(){
        return issueRepository.findAll()
        .stream()
                .map(issue -> new issueCreationResponseDto(
                        issue.getId(),
                        issue.getUser(),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus()
                ))
                        .toList();
    }

    public issueCreationResponseDto getIssueById(long id) {
        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));
                return new issueCreationResponseDto(
                        issue.getId(),
                        issue.getUser(),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus()
                );
    }

    public void deleteById(long id) {
        issue issue = issueRepository.findById(id)
                        .orElseThrow(
                                ()-> new issueNotFound("issue doen't exist"));
        issueRepository.delete(issue);
    }

    public issueUpdateResponseDto update(long id, issueUpdateRequestDto request) {
        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));

        issue.setTitle(request.title());
        issue.setDescription(request.description());
        issue.setLocation(request.location());
        return new issueUpdateResponseDto(
                issue.getId(),
                issue.getUser(),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus()
        );

    }

    public issueAssignResponseDto assign(long id, issueAssignRequestDto request) {
        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));
        User staff = UserRepository.findById(request.staff_id()).
                orElseThrow(()-> new UserNotFound("USER not found"));
        issue.setStaff(staff);
        return new issueAssignResponseDto(
                issue.getId(),
                issue.getUser(),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus(),
                issue.getStaff()
        );
    }
}
