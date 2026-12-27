package com.example.jobportal.dto;

import java.time.LocalDateTime;

public class JobResponse {

    private String id;
    private String title;
    private String description;
    private String company;
    private String location;
    private String jobType;
    private String experience;
    private String salary;
    private String skills;
    private String recruiterEmail;
    private LocalDateTime createdAt;

    public JobResponse(String id, String title, String description,
                       String company, String location, String jobType,
                       String experience, String salary, String skills,
                       String recruiterEmail, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.company = company;
        this.location = location;
        this.jobType = jobType;
        this.experience = experience;
        this.salary = salary;
        this.skills = skills;
        this.recruiterEmail = recruiterEmail;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getJobType() {
        return jobType;
    }

    public String getExperience() {
        return experience;
    }

    public String getSalary() {
        return salary;
    }

    public String getSkills() {
        return skills;
    }

    public String getRecruiterEmail() {
        return recruiterEmail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
