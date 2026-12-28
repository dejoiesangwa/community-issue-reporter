package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginResponseDto;
import com.miniProjects.communityIssueReporter.Services.AuthService;
import com.miniProjects.communityIssueReporter.Services.issueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class authControllers {
    private final AuthService UserService;

    public authControllers( AuthService authService) {
        this.UserService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserCreationResponseDto> createUser(
            @Valid @RequestBody UserCreationRequestDto request
    ) {
        UserCreationResponseDto response = UserService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @PostMapping("/register-staff")
    public ResponseEntity<UserCreationResponseDto> createStaff(
            @Valid @RequestBody UserCreationRequestDto request
    ) {
        UserCreationResponseDto response = UserService.registerStaff(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @PostMapping("/register-admin")
    public ResponseEntity<UserCreationResponseDto> createAdmin(
            @Valid @RequestBody UserCreationRequestDto request
    ) {
        UserCreationResponseDto response = UserService.registerAdmin(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getCurrentUser() {
        return ResponseEntity.ok(UserService.getCurrentUser());
    }

    @PostMapping("/login")
    public ResponseEntity<loginResponseDto> login( @Valid @RequestBody loginRequestDto request) {
        loginResponseDto response = UserService.login(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
