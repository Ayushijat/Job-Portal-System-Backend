package com.example.jobportal.dto;

import com.example.jobportal.model.Application;

public class ApplicationMapper {

    public static ApplicationResponse toResponse(Application application) {

        return new ApplicationResponse(
                application.getId(),
                application.getJobId(),
                application.getJobTitle(),
                application.getCompany(),
                application.getApplicantEmail(),
                application.getApplicantName(),
                application.getResumeUrl(),
                application.getCoverLetter(),
                application.getStatus(),
                application.getAppliedAt(),
                application.getUpdatedAt()
        );
    }
}
