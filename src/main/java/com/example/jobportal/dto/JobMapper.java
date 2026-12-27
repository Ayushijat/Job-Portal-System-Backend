package com.example.jobportal.dto;

import com.example.jobportal.model.Job;

public class JobMapper {

    public static JobResponse toResponse(Job job) {
        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getCompany(),
                job.getLocation(),
                job.getJobType(),
                job.getExperience(),
                job.getSalary(),
                job.getSkills(),
                job.getRecruiterEmail(),
                job.getCreatedAt()
        );
    }
}