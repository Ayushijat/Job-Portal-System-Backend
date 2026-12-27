package com.example.jobportal.service;

import com.example.jobportal.dto.JobMapper;
import com.example.jobportal.dto.JobRequest;
import com.example.jobportal.dto.JobResponse;
import com.example.jobportal.model.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }

    public JobResponse createJob(JobRequest request, String recruiterEmail){
        Job job = new Job();

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());
        job.setJobType(request.getJobType());
        job.setExperience(request.getExperience());
        job.setSalary(request.getSalary());
        job.setSkills(request.getSkills());

        job.setRecruiterEmail(recruiterEmail);
        job.setCreatedAt(LocalDateTime.now());
        job.setUpdatedAt(LocalDateTime.now());

        Job savedJob = jobRepository.save(job);

        return JobMapper.toResponse(savedJob);
    }

    public List<JobResponse> getAllJobs(){
        return jobRepository.findAll()
                .stream()
                .map(JobMapper::toResponse)
                .toList();
    }

    public JobResponse getJobById(String id){
        Job job = jobRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Job not found"
                ));
        return JobMapper.toResponse(job);
    }

    public JobResponse updateJob(
            String id,
            JobRequest request,
            String recruiterEmail){
        Job job = jobRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Job not found"
                ));

        if(!job.getRecruiterEmail().equals(recruiterEmail)){
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "you cannot update another recruiter's job"
            );
        }

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());;
        job.setJobType(request.getJobType());
        job.setExperience(request.getExperience());
        job.setSalary(request.getSalary());
        job.setSkills(request.getSkills());

        job.setUpdatedAt(LocalDateTime.now());

        Job updatedJob = jobRepository.save(job);
        return JobMapper.toResponse(updatedJob);
    }

    public void deleteJob(String id,String recruiterEmail){
        Job job = jobRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Job not found"
                ));

        if(!job.getRecruiterEmail().equals(recruiterEmail)){
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot delete another recruiter's job"
            );
        }
        jobRepository.delete(job);
    }

}
