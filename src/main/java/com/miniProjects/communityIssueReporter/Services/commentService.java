package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.comment;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.Repositories.commentRepository;
import com.miniProjects.communityIssueReporter.Repositories.issueRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.time.LocalDate;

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
                savedComment.getIssue(),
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
}
