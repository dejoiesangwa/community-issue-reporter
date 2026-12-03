package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginResponseDto;
import com.miniProjects.communityIssueReporter.Entities.User;
import com.miniProjects.communityIssueReporter.Exceptions.UserAlreadyExists;
import com.miniProjects.communityIssueReporter.Exceptions.invalidCredentials;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import com.miniProjects.communityIssueReporter.enums.role;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository UserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;

    public UserService(UserRepository UserRepository,PasswordEncoder passwordEncoder,AuthenticationManager authManager) {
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
        User.setEmail(UserCreationRequestDto.email());
        User.setPassword(
                passwordEncoder.encode(UserCreationRequestDto.password())
        );
        User.setUserRole(role.CITIZEN);
        UserRepository.save(User);
        return new UserCreationResponseDto(
                User.getId(), User.getFirstName(),User.getLastName(),User.getEmail(),User.getUserRole());
    }

    public loginResponseDto login(loginRequestDto request){
        String email = request.email().trim().toLowerCase();
        User User = new User();
        User.setEmail(email);
        User.setPassword(request.password());
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(User.getEmail(),User.getPassword()));

        if(authentication.isAuthenticated()){
            return new loginResponseDto(jwtService.generateToken());
        }
        return new loginResponseDto("jwtService.generateToken()");
    }
}
