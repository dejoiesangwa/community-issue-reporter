package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.AssignDtos.issueAssignResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreation.issueCreationResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos.issueStatusRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.statusDtos.issueStatusResponseDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.issueDtos.update.issueUpdateResponseDto;
import com.miniProjects.communityIssueReporter.Services.issueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class issueControllers {
    private final issueService issueService;
    public issueControllers(issueService issueService){
        this.issueService = issueService;
    }

    @PostMapping("/issue")
    public ResponseEntity<issueCreationResponseDto> issueCreation(
           @Valid @RequestBody issueCreationRequestDto request
    ){
      issueCreationResponseDto response =  issueService.create(request);
      return ResponseEntity
              .status(HttpStatus.CREATED)
              .body(response);
    }
    @GetMapping("/issues")
    public ResponseEntity<List<issueCreationResponseDto>> getAllIssues(){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(issueService.getAllIssues());
    }
    @GetMapping("issue/{id}")
    public ResponseEntity<issueCreationResponseDto> getIssue(
            @PathVariable long id
    ) {
        issueCreationResponseDto response = issueService.getIssueById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(response);
    }
    @DeleteMapping("/issue/{id}")
    public ResponseEntity<String> DeleteIssue(
            @PathVariable long id
    ){
        issueService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.GONE)
                .body("issue deleted");
    }
    @PutMapping("/issue/{id}")
    public ResponseEntity<issueUpdateResponseDto> updateIssue(
            @PathVariable long id,
           @Valid @RequestBody issueUpdateRequestDto request
    ){
        issueUpdateResponseDto response = issueService.update(id,request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    @PatchMapping("/issue/{id}/assign")
    public ResponseEntity<issueAssignResponseDto> assign(
            @PathVariable long id,
           @Valid @RequestBody issueAssignRequestDto request
    ){
        issueAssignResponseDto response = issueService.assign(id,request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    @PatchMapping("/issue/{id}/status")
    public ResponseEntity<issueStatusResponseDto> change_status(
            @PathVariable long id,
           @Valid @RequestBody issueStatusRequestDto request
    ){
       issueStatusResponseDto response = issueService.update_status(id,request);
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(response);
    }
    @GetMapping("/citizen/my-issues")
    public ResponseEntity<List<issueCreationResponseDto>> myIssues(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(issueService.findMyIssues());
    }
    @GetMapping("/staff/my-assigned-issues")
    public ResponseEntity<List<issueCreationResponseDto>> getAssignedIssues(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(issueService.getAssignedIssues());
    }
}
