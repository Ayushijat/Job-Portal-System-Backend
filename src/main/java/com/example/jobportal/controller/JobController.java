package com.example.jobportal.controller;

import com.example.jobportal.dto.JobRequest;
import com.example.jobportal.dto.JobResponse;
import com.example.jobportal.model.Job;
import com.example.jobportal.service.JobSearchService;
import com.example.jobportal.service.JobService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;
    private final JobSearchService jobSearchService;

    public JobController(JobService jobService,JobSearchService jobSearchService){
        this.jobService = jobService;
        this.jobSearchService = jobSearchService;
    }

    @PostMapping
    public ResponseEntity<JobResponse> createJob(
            @Valid @RequestBody JobRequest request,
            Authentication authentication){
        String recruiterEmail = authentication.getName();

        JobResponse response =
                jobService.createJob(request,recruiterEmail);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<JobResponse>> getAllJobs(){
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(
            @PathVariable String id){
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable String id,
            @Valid @RequestBody JobRequest request,
            Authentication authentication){

        JobResponse response = jobService.updateJob(
                id,
                request,
                authentication.getName()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable String id,
            Authentication authentication){
        jobService.deleteJob(id,authentication.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<JobResponse>> searchJobs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String experience,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ){

        if(page<0 || size<1 || size>100){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination parameters"
            );
        }
        if(!direction.equalsIgnoreCase("asc")
            && !direction.equalsIgnoreCase("desc")){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,"Invalid sort direction"
            );
        }
        Page<JobResponse> jobs = jobSearchService.searchJobs(
                keyword,location,jobType,experience,page,size,sortBy,direction
        );
        return ResponseEntity.ok(jobs);

    }


}
