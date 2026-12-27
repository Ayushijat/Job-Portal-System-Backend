
package com.example.jobportal.service;

import com.example.jobportal.dto.ApplicationMapper;
import com.example.jobportal.dto.ApplicationRequest;
import com.example.jobportal.dto.ApplicationResponse;
import com.example.jobportal.model.Application;
import com.example.jobportal.model.ApplicationStatus;
import com.example.jobportal.model.Job;
import com.example.jobportal.model.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public ApplicationServiceImpl(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository,
            UserRepository userRepository) {

        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ApplicationResponse applyForJob(
            String jobId,
            ApplicationRequest request,
            String applicantEmail) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found"));

        if (applicationRepository.existsByJobIdAndApplicantEmail(
                jobId, applicantEmail)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You have already applied for this job"
            );
        }

        User applicant = userRepository.findByEmail(applicantEmail)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Applicant not found"));

        Application application = new Application();

        application.setJobId(job.getId());
        application.setJobTitle(job.getTitle());
        application.setCompany(job.getCompany());

        application.setApplicantEmail(applicantEmail);
        application.setApplicantName(applicant.getName());

        application.setRecruiterEmail(job.getRecruiterEmail());

        application.setResumeUrl(request.getResumeUrl());
        application.setCoverLetter(request.getCoverLetter());

        application.setStatus(ApplicationStatus.APPLIED);

        LocalDateTime now = LocalDateTime.now();
        application.setAppliedAt(now);
        application.setUpdatedAt(now);

        Application saved = applicationRepository.save(application);

        return ApplicationMapper.toResponse(saved);
    }

    @Override
    public List<ApplicationResponse> getMyApplications(
            String applicantEmail) {

        return applicationRepository
                .findByApplicantEmail(applicantEmail)
                .stream()
                .map(ApplicationMapper::toResponse)
                .toList();
    }

    @Override
    public List<ApplicationResponse> getRecruiterApplications(
            String recruiterEmail) {

        return applicationRepository
                .findByRecruiterEmail(recruiterEmail)
                .stream()
                .map(ApplicationMapper::toResponse)
                .toList();
    }

    @Override
    public ApplicationResponse updateApplicationStatus(
            String applicationId,
            String status,
            String recruiterEmail) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));

        if (!recruiterEmail.equals(application.getRecruiterEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot update this application"
            );
        }

        ApplicationStatus newStatus;

        try {
            newStatus = ApplicationStatus.valueOf(
                    status.trim().toUpperCase()
            );
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid application status"
            );
        }

        application.setStatus(newStatus);
        application.setUpdatedAt(LocalDateTime.now());

        Application updated = applicationRepository.save(application);

        return ApplicationMapper.toResponse(updated);
    }
}
