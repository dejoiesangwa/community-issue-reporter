package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.commentDtos.commentResponseDto;
import com.miniProjects.communityIssueReporter.Services.commentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class commentControllers {
    private final commentService commentService;

    public commentControllers(commentService commentService) {
        this.commentService = commentService;
    }
    @PostMapping("/issue/{id}/comment")
    public ResponseEntity<commentResponseDto> addComment(
            @PathVariable long id,
            @Valid @RequestBody commentRequestDto request
    ){
        commentResponseDto response = commentService.addComment(id,request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping("/issue/{id}/comments")
    public ResponseEntity<List<commentResponseDto>> getComments(
            @PathVariable long id
    ){
       return  ResponseEntity
               .status(HttpStatus.OK)
               .body(commentService.getComments(id));
    }
}
