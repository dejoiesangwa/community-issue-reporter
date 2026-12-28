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
import com.miniProjects.communityIssueReporter.Exceptions.*;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.categoryRepository;
import com.miniProjects.communityIssueReporter.Repositories.commentRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import com.miniProjects.communityIssueReporter.enums.issueStatus;
import com.miniProjects.communityIssueReporter.enums.role;
import jakarta.transaction.Transactional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;



@Service
@Transactional
public class issueService {
    private final UserRepository UserRepository;
    private final categoryRepository categoryRepository;
    private final issueRepository issueRepository;
    private final statusHistoryService statusHistoryService;
    private final issueAccessService issueAccessService;
    private final commentRepository commentRepository;

    public issueService(UserRepository UserRepository,categoryRepository categoryRepository,issueRepository issueRepository,
                        statusHistoryService statusHistoryService, issueAccessService issueAccessService, commentRepository commentRepository) {
        this.UserRepository = UserRepository;
        this.categoryRepository = categoryRepository;
        this.issueRepository = issueRepository;
        this.statusHistoryService = statusHistoryService;
        this.issueAccessService = issueAccessService;
        this.commentRepository = commentRepository;
    }

    public issueCreationResponseDto create(issueCreationRequestDto request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken){
            throw new AuthenticationCredentialsNotFoundException("user is not authentication");
        }
        String email = authentication.getName();
        category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new categoryDoesntExists("category not found"));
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
        statusHistoryService.record(savedIssue, null, issueStatus.REPORTED, User, null);

        return new issueCreationResponseDto(
                savedIssue.getId(),
                toUserDto(savedIssue.getUser()),
                savedIssue.getTitle(),
                savedIssue.getCategory(),
                savedIssue.getDescription(),
                savedIssue.getLocation(),
                savedIssue.getDateReported(),
                savedIssue.getStatus(),
                toUserDto(savedIssue.getStaff())
        );
    }
    public List<issueCreationResponseDto> getAllIssues(){
        return issueRepository.findAll()
        .stream()
                .map(issue -> new issueCreationResponseDto(
                        issue.getId(),
                        toUserDto(issue.getUser()),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        toUserDto(issue.getStaff())
                ))
                        .toList();
    }

    public issueCreationResponseDto getIssueById(long id) {
        User user = issueAccessService.currentUser();
        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));
        issueAccessService.checkAccess(issue, user);
                return new issueCreationResponseDto(
                        issue.getId(),
                        toUserDto(issue.getUser()),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        toUserDto(issue.getStaff())
                );
    }

    public void deleteById(long id) {
        issue issue = issueRepository.findById(id)
                        .orElseThrow(
                                ()-> new issueNotFound("issue doen't exist"));
        commentRepository.deleteByIssue_Id(id);
        statusHistoryService.deleteForIssue(id);
        issueRepository.delete(issue);
    }

    public issueUpdateResponseDto update(long id, issueUpdateRequestDto request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException(
                    "User is not authenticated"
            );
        }
        User User = UserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFound("User not found"));

        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));

        if (issue.getUser().getId() != User.getId()) {
            throw new AccessDeniedException(
                    "You cannot update another citizen's issue"
            );
        }

        if (issue.getStatus() != issueStatus.REPORTED) {
            throw new InvalidIssueState(
                    "Only reported issues can be edited"
            );
        }

        issue.setTitle(request.title());
        issue.setDescription(request.description());
        issue.setLocation(request.location());
        return new issueUpdateResponseDto(
                issue.getId(),
                toUserDto(issue.getUser()),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus()
        );

    }

    public issueAssignResponseDto assign(long id, issueAssignRequestDto request) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Login required");
        }

        User admin = UserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFound("Admin not found"));

        if (admin.getRole() != role.ADMIN) {
            throw new AccessDeniedException("Only admins can assign issues");
        }

        issue issue = issueRepository.findById(id).
                orElseThrow(()-> new issueNotFound("issue not found"));
        if (issue.getStatus() != issueStatus.REPORTED) {
            throw new InvalidIssueState("Only reported issues can be assigned");
        }
        User staff = UserRepository.findById(request.staff_id()).
                orElseThrow(()-> new UserNotFound("USER not found"));
        if (staff.getRole() != role.STAFF) {
            throw  new InvalidAssignment(
                    "The selected user is not a staff member"
            );
        }
        issueStatus oldStatus = issue.getStatus();
        issue.setStaff(staff);
        issue.setStatus(issueStatus.ASSIGNED);
        statusHistoryService.record(issue, oldStatus, issueStatus.ASSIGNED, admin, null);
        return new issueAssignResponseDto(
                issue.getId(),
                toUserDto(issue.getUser()),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus(),
                toUserDto(issue.getStaff())
        );
    }

    public issueStatusResponseDto update_status(long id, issueStatusRequestDto request) {
        issue issue = issueRepository.findById(id)
                .orElseThrow(()-> new issueNotFound("issue not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken){
            throw new AuthenticationCredentialsNotFoundException("user is not authentication");
        }
        String email = authentication.getName();

        User User = UserRepository.findByEmail(email)
                .orElseThrow(()-> new UserNotFound("user not found"));

        if(issue.getStaff() == null || issue.getStaff().getId() != User.getId()){
            throw new NotAssignedToIssue("You are not assigned to this issue therefore you cant work on it");
        }
        issueStatus oldStatus = issue.getStatus();
        issueStatus newStatus = request.status();

        boolean valid = (oldStatus == issueStatus.ASSIGNED
                && newStatus == issueStatus.PROGRESS)
                || (oldStatus == issueStatus.PROGRESS
                && newStatus == issueStatus.RESOLVED)
                || (oldStatus == issueStatus.RESOLVED
                && newStatus == issueStatus.CLOSED);

        if (!valid) {
            throw new InvalidIssueState("Invalid status change");
        }

        String resolution = request.resolution();

        if (newStatus == issueStatus.RESOLVED) {
            if (resolution == null || resolution.isBlank()) {
                throw new InvalidIssueState("Provide resolution details");
            }
        } else if (newStatus == issueStatus.CLOSED) {
            if (!statusHistoryService.hasResolution(id)) {
                if (resolution == null || resolution.isBlank()) {
                    throw new InvalidIssueState("Provide resolution before closing");
                }
            } else {
                resolution = null;
            }
        } else {
            resolution = null;
        }

        issue.setStatus(newStatus);
        statusHistoryService.record(issue, oldStatus, newStatus, User, resolution);
        return new issueStatusResponseDto(
                issue.getId(),
                toUserDto(issue.getUser()),
                issue.getTitle(),
                issue.getCategory(),
                issue.getDescription(),
                issue.getLocation(),
                issue.getDateReported(),
                issue.getStatus(),
                toUserDto(issue.getStaff())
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
                        toUserDto(issue.getUser()),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        toUserDto(issue.getStaff())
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
                        toUserDto(issue.getUser()),
                        issue.getTitle(),
                        issue.getCategory(),
                        issue.getDescription(),
                        issue.getLocation(),
                        issue.getDateReported(),
                        issue.getStatus(),
                        toUserDto(issue.getStaff())
                ))
                .toList();
    }
    private UserResponseDto toUserDto(User user) {
        if (user == null) {
            return null;
        }
        return new UserResponseDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
