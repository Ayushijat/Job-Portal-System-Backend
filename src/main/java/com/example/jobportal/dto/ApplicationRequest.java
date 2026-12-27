package com.example.jobportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationRequest {

    @Size(max=500, message = "Resume URL cannot exceed 500 characters")
    private String resumeUrl;

    @NotBlank(message = "Cover letter cannot be empty")
    @Size(max=2000,message = "Cover letter cannot exceed 2000 characters")
    private String coverLetter;

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
}
