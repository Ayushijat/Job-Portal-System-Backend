
package com.example.jobportal.controller;

import com.example.jobportal.model.SavedJob;
import com.example.jobportal.service.SavedJobService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saved-jobs")
public class SavedJobController {

    private final SavedJobService savedJobService;

    public SavedJobController(SavedJobService savedJobService) {
        this.savedJobService = savedJobService;
    }

    // Save a job
    @PostMapping("/{jobId}")
    public ResponseEntity<SavedJob> saveJob(
            @PathVariable String jobId,
            Authentication authentication) {

        String userEmail = authentication.getName();

        SavedJob savedJob =
                savedJobService.saveJob(jobId, userEmail);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedJob);
    }

    // Get all saved jobs of logged-in user
    @GetMapping
    public ResponseEntity<List<SavedJob>> getSavedJobs(
            Authentication authentication) {

        String userEmail = authentication.getName();

        return ResponseEntity.ok(
                savedJobService.getSavedJobs(userEmail)
        );
    }

    // Remove a saved job
    @DeleteMapping("/{jobId}")
    public ResponseEntity<Void> removeSavedJob(
            @PathVariable String jobId,
            Authentication authentication) {

        String userEmail = authentication.getName();

        savedJobService.removeSavedJob(jobId, userEmail);

        return ResponseEntity.noContent().build();
    }
}
