package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.enums.role;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class issueAccessService {
    private final UserRepository UserRepository;

    public issueAccessService(UserRepository UserRepository) {
        this.UserRepository = UserRepository;
    }

    public User currentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Login required");
        }
        return UserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFound("User not found"));
    }

    public void checkAccess(issue issue, User user) {
        boolean owner = issue.getUser().getId() == user.getId();
        boolean assigned = user.getRole() == role.STAFF && issue.getStaff() != null
                && issue.getStaff().getId() == user.getId();

        if (user.getRole() != role.ADMIN && !owner && !assigned) {
            throw new AccessDeniedException("You cannot access this issue");
        }
    }
}
