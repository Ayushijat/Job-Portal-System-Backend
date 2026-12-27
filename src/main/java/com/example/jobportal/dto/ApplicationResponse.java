package com.example.jobportal.dto;

import com.example.jobportal.model.ApplicationStatus;

import java.time.LocalDateTime;

public class ApplicationResponse {
    private String id;
    private String jobId;
    private String jobTitle;
    private String company;

    private String applicantEmail;
    private String applicantName;

    private String resumeUrl;
    private String coverLetter;

    private ApplicationStatus status;

    private LocalDateTime appliedAt;
    private LocalDateTime updatedAt;

    public ApplicationResponse(
            String id,
            String jobId,
            String jobTitle,
            String company,
            String applicantEmail,
            String applicantName,
            String resumeUrl,
            String coverLetter,
            ApplicationStatus status,
            LocalDateTime appliedAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.company = company;
        this.applicantEmail = applicantEmail;
        this.applicantName = applicantName;
        this.resumeUrl = resumeUrl;
        this.coverLetter = coverLetter;
        this.status = status;
        this.appliedAt = appliedAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public String getJobId() { return jobId; }
    public String getJobTitle() { return jobTitle; }
    public String getCompany() { return company; }
    public String getApplicantEmail() { return applicantEmail; }
    public String getApplicantName() { return applicantName; }
    public String getResumeUrl() { return resumeUrl; }
    public String getCoverLetter() { return coverLetter; }
    public ApplicationStatus getStatus() { return status; }
    public LocalDateTime getAppliedAt() { return appliedAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

}
