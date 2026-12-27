
package com.example.jobportal.service;

import com.example.jobportal.model.Job;
import com.example.jobportal.model.SavedJob;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.SavedJobRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository savedJobRepository;
    private final JobRepository jobRepository;

    public SavedJobServiceImpl(
            SavedJobRepository savedJobRepository,
            JobRepository jobRepository) {

        this.savedJobRepository = savedJobRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public SavedJob saveJob(String jobId, String userEmail) {

        // Check whether the job exists
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Job not found"
                ));

        // Prevent duplicate bookmarks
        if (savedJobRepository.existsByUserEmailAndJobId(
                userEmail, jobId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Job is already saved"
            );
        }

        SavedJob savedJob = new SavedJob();

        savedJob.setJobId(job.getId());
        savedJob.setUserEmail(userEmail);
        savedJob.setSavedAt(LocalDateTime.now());

        return savedJobRepository.save(savedJob);
    }

    @Override
    public List<SavedJob> getSavedJobs(String userEmail) {

        return savedJobRepository.findByUserEmail(userEmail);
    }

    @Override
    public void removeSavedJob(String jobId, String userEmail) {

        SavedJob savedJob = savedJobRepository
                .findByUserEmailAndJobId(userEmail, jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Saved job not found"
                ));

        savedJobRepository.delete(savedJob);
    }
}
