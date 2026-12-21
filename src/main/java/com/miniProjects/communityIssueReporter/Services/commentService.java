package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.comment;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.commentRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.time.LocalDate;
import java.util.List;

@Service
public class commentService {
    private final commentRepository commentRepository;
    private final issueRepository issueRepository;
    private final UserRepository UserRepository;

    public commentService(commentRepository commentRepository,issueRepository issueRepository,UserRepository UserRepository) {
        this.commentRepository = commentRepository;
        this.issueRepository = issueRepository;
        this.UserRepository = UserRepository;
    }
    @Transactional
    public commentResponseDto  addComment(long id, commentRequestDto request){
        issue issue = issueRepository.findById(id)
                .orElseThrow(()-> new UserNotFound("user not found"));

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
                        new UserResponseDto(
                                savedComment.getIssue().getUser().getId(),
                                savedComment.getIssue().getUser().getFirstName(),
                                savedComment.getIssue().getUser().getLastName(),
                                savedComment.getIssue().getUser().getEmail(),
                                savedComment.getIssue().getUser().getRole()
                        ),
                        savedComment.getIssue().getTitle(),
                        savedComment.getIssue().getCategory(),
                        savedComment.getIssue().getDescription(),
                        savedComment.getIssue().getLocation(),
                        savedComment.getIssue().getDateReported(),
                        savedComment.getIssue().getStatus(),
                        new UserResponseDto(
                                savedComment.getIssue().getStaff().getId(),
                                savedComment.getIssue().getStaff().getFirstName(),
                                savedComment.getIssue().getStaff().getLastName(),
                                savedComment.getIssue().getStaff().getEmail(),
                                savedComment.getIssue().getStaff().getRole()
                        )
                ),
                savedComment.getDescription(),
                new UserResponseDto(
                        savedComment.getcommenter().getId(),
                        savedComment.getcommenter().getFirstName(),
                        savedComment.getcommenter().getLastName(),
                        savedComment.getcommenter().getEmail(),
                        savedComment.getcommenter().getRole()
                ),
                savedComment.getCommentDate()

        );
    }
    public List<commentResponseDto> getComments(long id){
        return commentRepository.findByIssueId(id)
                .stream()
                .map(comment -> new commentResponseDto(
                        comment.getId(),
                        new issueCreationResponseDto(
                                comment.getIssue().getId(),
                                new UserResponseDto(
                                        comment.getIssue().getUser().getId(),
                                        comment.getIssue().getUser().getFirstName(),
                                        comment.getIssue().getUser().getLastName(),
                                        comment.getIssue().getUser().getEmail(),
                                        comment.getIssue().getUser().getRole()
                                ),
                                comment.getIssue().getTitle(),
                                comment.getIssue().getCategory(),
                                comment.getIssue().getDescription(),
                                comment.getIssue().getLocation(),
                                comment.getIssue().getDateReported(),
                                comment.getIssue().getStatus(),
                                new UserResponseDto(
                                        comment.getIssue().getStaff().getId(),
                                        comment.getIssue().getStaff().getFirstName(),
                                        comment.getIssue().getStaff().getLastName(),
                                        comment.getIssue().getStaff().getEmail(),
                                        comment.getIssue().getStaff().getRole()
                                )
                        ),
                        comment.getDescription(),
                        new UserResponseDto(
                                comment.getcommenter().getId(),
                                comment.getcommenter().getFirstName(),
                                comment.getcommenter().getLastName(),
                                comment.getcommenter().getEmail(),
                                comment.getcommenter().getRole()
                        ),
                        comment.getCommentDate()

                )).toList();
    }
}
