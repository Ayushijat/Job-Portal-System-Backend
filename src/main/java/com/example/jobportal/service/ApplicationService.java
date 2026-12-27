package com.example.jobportal.service;

import com.example.jobportal.dto.ApplicationRequest;
import com.example.jobportal.dto.ApplicationResponse;

import java.util.List;

public interface ApplicationService {
    ApplicationResponse applyForJob(
            String jobId,
            ApplicationRequest request,
            String applicationEmail
    );
    List<ApplicationResponse> getMyApplications(String applicationEmail);

    List<ApplicationResponse> getRecruiterApplications(String recruiterEmail);

    ApplicationResponse updateApplicationStatus(
            String applicationId,
            String status,
            String recruiterEmail
    );
}
