package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos.issueStatusRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos.issueStatusResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.NotAssignedToIssue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Exceptions.categoryAlreadyExists;
import com.miniProjects.communityIssueReporter.Exceptions.issueNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.nio.channels.AcceptPendingException;
import java.nio.file.AccessDeniedException;
import java.time.LocalDate;
import java.util.List;



@Service
@Transactional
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
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken){
            throw new AcceptPendingException();
        }
        String email = authentication.getName();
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
                new UserResponseDto(
                        savedIssue.getUser().getId(),
                        savedIssue.getUser().getFirstName(),
                        savedIssue.getUser().getLastName(),
                        savedIssue.getUser().getEmail(),
                        savedIssue.getUser().getRole()
                ),
                savedIssue.getTitle(),
                savedIssue.getCategory(),
                savedIssue.getDescription(),
                savedIssue.getLocation(),
                savedIssue.getDateReported(),
                savedIssue.getStatus(),
                new UserResponseDto(
                        savedIssue.getStaff().getId(),
                        savedIssue.getStaff().getFirstName(),
                        savedIssue.getStaff().getLastName(),
                        savedIssue.getStaff().getEmail(),
                        savedIssue.getStaff().getRole()
                )
        );
    }
    public List<issueCreationResponseDto> getAllIssues(){
        return issueRepository.findAll()
        .stream()
                .map(issue -> new issueCreationResponseDto(
                        issue.getId(),
                        new UserResponseDto(
                                issue.getUser().getId(),
                                issue.getUser().getFirstName(),
                                issue.getUser().getLastName(),
                                issue.getUser().getEmail(),
                                issue.getUser().getRole()
                        ),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        new UserResponseDto(
                                issue.getStaff().getId(),
                                issue.getStaff().getFirstName(),
                                issue.getStaff().getLastName(),
                                issue.getStaff().getEmail(),
                                issue.getStaff().getRole()
                        )
                ))
                        .toList();
    }

    public issueCreationResponseDto getIssueById(long id) {
        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));
                return new issueCreationResponseDto(
                        issue.getId(),
                        new UserResponseDto(
                                issue.getUser().getId(),
                                issue.getUser().getFirstName(),
                                issue.getUser().getLastName(),
                                issue.getUser().getEmail(),
                                issue.getUser().getRole()
                        ),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        new UserResponseDto(
                                issue.getStaff().getId(),
                                issue.getStaff().getFirstName(),
                                issue.getStaff().getLastName(),
                                issue.getStaff().getEmail(),
                                issue.getStaff().getRole()
                        )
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
                new UserResponseDto(
                        issue.getUser().getId(),
                        issue.getUser().getFirstName(),
                        issue.getUser().getLastName(),
                        issue.getUser().getEmail(),
                        issue.getUser().getRole()
                ),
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
        issue.setStatus(issueStatus.ASSIGNED);
        return new issueAssignResponseDto(
                issue.getId(),
                new UserResponseDto(
                        issue.getUser().getId(),
                        issue.getUser().getFirstName(),
                        issue.getUser().getLastName(),
                        issue.getUser().getEmail(),
                        issue.getUser().getRole()
                ),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus(),
                new UserResponseDto(
                        issue.getStaff().getId(),
                        issue.getStaff().getFirstName(),
                        issue.getStaff().getLastName(),
                        issue.getStaff().getEmail(),
                        issue.getStaff().getRole()
                )
        );
    }

    public issueStatusResponseDto update_status(long id, issueStatusRequestDto request) {
        issue issue = issueRepository.findById(id)
                .orElseThrow(()-> new issueNotFound("issue not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken){
            throw new AcceptPendingException();
        }
        String email = authentication.getName();

        User User = UserRepository.findByEmail(email)
                .orElseThrow(()-> new UserNotFound("user not found"));

        if(issue.getStaff() == null || issue.getStaff().getId() != User.getId()){
            throw new NotAssignedToIssue("You are not assigned to this issue therefore you cant work on it");
        }
        issue.setStatus(request.status());
        return new issueStatusResponseDto(
                issue.getId(),
                new UserResponseDto(
                        issue.getUser().getId(),
                        issue.getUser().getFirstName(),
                        issue.getUser().getLastName(),
                        issue.getUser().getEmail(),
                        issue.getUser().getRole()
                ),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus(),
                new UserResponseDto(
                        issue.getStaff().getId(),
                        issue.getStaff().getFirstName(),
                        issue.getStaff().getLastName(),
                        issue.getStaff().getEmail(),
                        issue.getStaff().getRole()
                )
        );
    }
    public List<issueCreationResponseDto> findMyIssues(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken){
        throw new AuthenticationCredentialsNotFoundException(
                "User is not authenticated");
        }
        String email = authentication.getName();
        return issueRepository.findMyIssuesByEmail(email)
                .stream()
                .map(issue -> new issueCreationResponseDto(
                        issue.getId(),
                        new UserResponseDto(
                                issue.getUser().getId(),
                                issue.getUser().getFirstName(),
                                issue.getUser().getLastName(),
                                issue.getUser().getEmail(),
                                issue.getUser().getRole()
                        ),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        new UserResponseDto(
                                issue.getStaff().getId(),
                                issue.getStaff().getFirstName(),
                                issue.getStaff().getLastName(),
                                issue.getStaff().getEmail(),
                                issue.getStaff().getRole()
                        )
                ))
                .toList();
    }
    public List<issueCreationResponseDto> getAssignedIssues(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null|| !authentication.isAuthenticated() ||
        authentication instanceof AnonymousAuthenticationToken){
            throw new AuthenticationCredentialsNotFoundException("User is not authenticated");
        }
        String email = authentication.getName();
        return issueRepository.findAssignedIssuesByStaffEmail(email)
                .stream()
                .map(issue -> new issueCreationResponseDto(
                        issue.getId(),
                        new UserResponseDto(
                                issue.getUser().getId(),
                                issue.getUser().getFirstName(),
                                issue.getUser().getLastName(),
                                issue.getUser().getEmail(),
                                issue.getUser().getRole()
                        ),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        new UserResponseDto(
                                issue.getStaff().getId(),
                                issue.getStaff().getFirstName(),
                                issue.getStaff().getLastName(),
                                issue.getStaff().getEmail(),
                                issue.getStaff().getRole()
                        )
                ))
                .toList();
    }
}
