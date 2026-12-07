//package com.miniProjects.communityIssueReporter.Controllers;
//
//import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationRequestDto;
//import com.miniProjects.communityIssueReporter.Dtos.issueDtos.issueCreationResponseDto;
//import com.miniProjects.communityIssueReporter.Services.issueService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api")
//public class issueControllers {
//    private final issueService issueService;
//    public issueControllers(issueService issueService){
//        this.issueService = issueService;
//    }
//
//    @PostMapping("/issues")
//    public ResponseEntity<issueCreationResponseDto> issueCreation(
//            @RequestBody issueCreationRequestDto request
//    ){
//      issueCreationResponseDto response =  issueService.create(request);
//      return ResponseEntity
//              .status(HttpStatus.CREATED)
//              .body(response);
//    }
//
//}
