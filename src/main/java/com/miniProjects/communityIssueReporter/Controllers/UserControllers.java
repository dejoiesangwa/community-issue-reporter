package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.UserDtos.UserCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.login.loginResponseDto;
import com.miniProjects.communityIssueReporter.Services.AuthService;
import com.miniProjects.communityIssueReporter.Services.issueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserControllers {
    private final AuthService UserService;
    private final issueService issueService;
    public UserControllers(issueService issueService, AuthService userService) {
        this.UserService = userService;
        this.issueService = issueService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserCreationResponseDto> createUser(
            @Valid @RequestBody UserCreationRequestDto request
        ){
    UserCreationResponseDto response = UserService.register(request);
    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
}
    @PostMapping("/login")
    public ResponseEntity<loginResponseDto> login(@RequestBody loginRequestDto request){
        loginResponseDto response = UserService.login(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    @PostMapping("/issues")
    public ResponseEntity<issueCreationResponseDto> issueCreation(
            @RequestBody issueCreationRequestDto request
    ){
        issueCreationResponseDto response =  issueService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
