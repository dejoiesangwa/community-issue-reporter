package com.miniProjects.communityIssueReporter.Controllers;

import com.miniProjects.communityIssueReporter.Dtos.statusHistoryDtos.statusHistoryResponseDto;
import com.miniProjects.communityIssueReporter.Services.statusHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class statusHistoryControllers {
    private final statusHistoryService statusHistoryService;

    public statusHistoryControllers(statusHistoryService statusHistoryService) {
        this.statusHistoryService = statusHistoryService;
    }

    @GetMapping("/issue/{id}/status-history")
    public ResponseEntity<List<statusHistoryResponseDto>> getHistory(
            @PathVariable long id) {
        return ResponseEntity.ok(statusHistoryService.getHistory(id));
    }
}
