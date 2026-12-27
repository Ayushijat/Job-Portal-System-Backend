
package com.example.jobportal.controller;

import com.example.jobportal.dto.ApplicationRequest;
import com.example.jobportal.dto.ApplicationResponse;
import com.example.jobportal.dto.UpdateApplicationStatusRequest;
import com.example.jobportal.service.ApplicationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Job seeker applies for a job
    @PostMapping("/jobs/{jobId}")
    public ResponseEntity<ApplicationResponse> applyForJob(
            @PathVariable String jobId,
            @Valid @RequestBody ApplicationRequest request,
            Authentication authentication) {

        String applicantEmail = authentication.getName();

        ApplicationResponse response =
                applicationService.applyForJob(
                        jobId,
                        request,
                        applicantEmail
                );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Job seeker views their applications
    @GetMapping("/my")
    public ResponseEntity<List<ApplicationResponse>> getMyApplications(
            Authentication authentication) {

        String applicantEmail = authentication.getName();

        return ResponseEntity.ok(
                applicationService.getMyApplications(applicantEmail)
        );
    }

    // Recruiter views applications received
    @GetMapping("/recruiter")
    public ResponseEntity<List<ApplicationResponse>> getRecruiterApplications(
            Authentication authentication) {

        String recruiterEmail = authentication.getName();

        return ResponseEntity.ok(
                applicationService.getRecruiterApplications(recruiterEmail)
        );
    }

    // Recruiter updates application status
    @PatchMapping("/{applicationId}/status")
    public ResponseEntity<ApplicationResponse> updateApplicationStatus(
            @PathVariable String applicationId,
            @Valid @RequestBody UpdateApplicationStatusRequest request,
            Authentication authentication) {

        String recruiterEmail = authentication.getName();


        ApplicationResponse response =
                applicationService.updateApplicationStatus(
                        applicationId,
                        request.getStatus(),
                        recruiterEmail
                );

        return ResponseEntity.ok(response);
    }
}
