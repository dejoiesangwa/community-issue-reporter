package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationRequestDto;
import com.miniProjects.communityIssueReporter.Dtos.categoryDto.creation.categoryCreationResponseDto;
import com.miniProjects.communityIssueReporter.Entities.category;
import com.miniProjects.communityIssueReporter.Entities.issue;
import com.miniProjects.communityIssueReporter.Services.categoryService;
import com.miniProjects.communityIssueReporter.Services.issueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class categoryControllers {
    private final categoryService categoryService;

    public categoryControllers(categoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/category")
    public ResponseEntity<categoryCreationResponseDto> create(
            @Valid @RequestBody categoryCreationRequestDto request
){
    categoryCreationResponseDto response = categoryService.create(request);
    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }
    @GetMapping("/categories")
    public ResponseEntity<List<category>> issueCreation(){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(categoryService.getAllCategories());
    }
    @DeleteMapping("/category/{id}")
    public ResponseEntity<String> DeleteCategory(
            @PathVariable long id
    ){
        categoryService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("issue deleted");
    }
}
