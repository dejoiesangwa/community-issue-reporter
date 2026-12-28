package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Exceptions.UserAlreadyExists;
import com.miniProjects.communityIssueReporter.Exceptions.UserNotFound;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.enums.role;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AuthService {
    private final JwtService JwtService;
    private final UserRepository UserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;

    public AuthService(JwtService JwtService,UserRepository UserRepository, PasswordEncoder passwordEncoder, AuthenticationManager authManager) {
        this.JwtService = JwtService;
        this.UserRepository = UserRepository;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
    }
    public UserCreationResponseDto register(UserCreationRequestDto UserCreationRequestDto){
        String email = UserCreationRequestDto.email().trim().toLowerCase();
        if(UserRepository.existsByEmail(email)){
            throw new UserAlreadyExists("The user already exists");
        }
        User User = new User();
        User.setFirstName(UserCreationRequestDto.firstName());
        User.setLastName(UserCreationRequestDto.lastName());
        User.setEmail(email);
        User.setPassword(
                passwordEncoder.encode(UserCreationRequestDto.password())
        );
        User.setUserRole(role.CITIZEN);
        UserRepository.save(User);
        return new UserCreationResponseDto(
                User.getId(), User.getFirstName(),User.getLastName(),User.getEmail(),User.getRole());
    }

    public loginResponseDto login(loginRequestDto request){
        String email = request.email().trim().toLowerCase();
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(email,request.password()));
        User user = UserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
        return new loginResponseDto(
                JwtService.generateToken(user),
                "Bearer",
                new UserResponseDto(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getRole()
                ));
    }

    public UserResponseDto getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AuthenticationCredentialsNotFoundException("Login required");
        }
        User user = UserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFound("User not found"));
        return new UserResponseDto(user.getId(), user.getFirstName(),
                user.getLastName(), user.getEmail(), user.getRole());
    }

    public UserCreationResponseDto registerStaff(@Valid UserCreationRequestDto request) {
        String email = request.email().trim().toLowerCase();
        if(UserRepository.existsByEmail(email)){
            throw new UserAlreadyExists("The user already exists");
        }
        User User = new User();
        User.setFirstName(request.firstName());
        User.setLastName(request.lastName());
        User.setEmail(email);
        User.setPassword(
                passwordEncoder.encode(request.password())
        );
        User.setUserRole(role.STAFF);
        UserRepository.save(User);
        return new UserCreationResponseDto(
                User.getId(), User.getFirstName(),User.getLastName(),User.getEmail(),User.getRole());
    }
    public UserCreationResponseDto registerAdmin(@Valid UserCreationRequestDto request) {
        if (UserRepository.existsByUserRole(role.ADMIN)) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()
                    || authentication instanceof AnonymousAuthenticationToken) {
                throw new AccessDeniedException("Only an admin can register another admin");
            }
            User currentUser = UserRepository.findByEmail(authentication.getName())
                    .orElseThrow(() -> new AccessDeniedException("Admin account not found"));
            if (currentUser.getRole() != role.ADMIN) {
                throw new AccessDeniedException("Only an admin can register another admin");
            }
        }

        String email = request.email().trim().toLowerCase();
        if(UserRepository.existsByEmail(email)){
            throw new UserAlreadyExists("The user already exists");
        }
        User User = new User();
        User.setFirstName(request.firstName());
        User.setLastName(request.lastName());
        User.setEmail(email);
        User.setPassword(
                passwordEncoder.encode(request.password())
        );
        User.setUserRole(role.ADMIN);
        UserRepository.save(User);
        return new UserCreationResponseDto(
                User.getId(), User.getFirstName(),User.getLastName(),User.getEmail(),User.getRole());
    }
}
