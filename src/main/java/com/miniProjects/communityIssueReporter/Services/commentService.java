package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.comment;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Exceptions.issueNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.commentRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class commentService {
    private final commentRepository commentRepository;
    private final issueRepository issueRepository;
    private final UserRepository UserRepository;
    private final issueAccessService issueAccessService;

    public commentService(commentRepository commentRepository,issueRepository issueRepository,UserRepository UserRepository, issueAccessService issueAccessService) {
        this.commentRepository = commentRepository;
        this.issueRepository = issueRepository;
        this.UserRepository = UserRepository;
        this.issueAccessService = issueAccessService;
    }
    @Transactional
    public commentResponseDto  addComment(long id, commentRequestDto request){
        issue issue = issueRepository.findById(id)
                .orElseThrow(()-> new issueNotFound("issue not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null|| !authentication.isAuthenticated() ||
        authentication instanceof AnonymousAuthenticationToken){
            throw new AuthenticationCredentialsNotFoundException("user not authenticated");
        }
        String email = authentication.getName();
        User User = UserRepository.findByEmail(email)
                .orElseThrow(()-> new UserNotFound("User not found"));
        comment comment = new comment();
        comment.setCommentDate(LocalDate.now());
        comment.setcommenter(User);
        comment.setDescription(request.description());
        comment.setIssue(issue);
        comment savedComment = commentRepository.save(comment);

        return new commentResponseDto(
                savedComment.getId(),
                new issueCreationResponseDto(
                        savedComment.getIssue().getId(),
                        toUserResponse(savedComment.getIssue().getUser()),
                        savedComment.getIssue().getTitle(),
                        savedComment.getIssue().getCategory(),
                        savedComment.getIssue().getDescription(),
                        savedComment.getIssue().getLocation(),
                        savedComment.getIssue().getDateReported(),
                        savedComment.getIssue().getStatus(),
                        toUserResponse(savedComment.getIssue().getStaff())
                ),
                savedComment.getDescription(),
                toUserResponse(savedComment.getcommenter()),
                savedComment.getCommentDate()

        );
    }
    public List<commentResponseDto> getComments(long id){
        User user = issueAccessService.currentUser();
        issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new issueNotFound("Issue not found"));
        issueAccessService.checkAccess(issue, user);
        return commentRepository.findByIssueId(id)
                .stream()
                .map(comment -> new commentResponseDto(
                        comment.getId(),
                        new issueCreationResponseDto(
                                comment.getIssue().getId(),
                                toUserResponse(comment.getIssue().getUser()),
                                comment.getIssue().getTitle(),
                                comment.getIssue().getCategory(),
                                comment.getIssue().getDescription(),
                                comment.getIssue().getLocation(),
                                comment.getIssue().getDateReported(),
                                comment.getIssue().getStatus(),
                                toUserResponse(comment.getIssue().getStaff())
                        ),
                        comment.getDescription(),
                        toUserResponse(comment.getcommenter()),
                        comment.getCommentDate()

                )).toList();
    }

    private UserResponseDto toUserResponse(User user) {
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
