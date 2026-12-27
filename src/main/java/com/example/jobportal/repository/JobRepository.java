package com.example.jobportal.repository;

import com.example.jobportal.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JobRepository extends MongoRepository<Job,String> {

    List<Job> findByRecruiterEmail(String recruiterEmail);

    Page<Job> findByTitleContainingIgnoreCaseOrCompanyContainingIgnoreCaseOrSkillsContainingIgnoreCase(
            String title,
            String company,
            String skills,
            Pageable pageable
    );

    Page<Job> findByLocationIgnoreCaseAndJobTypeIgnoreCase(
            String location,
            String jobType,
            Pageable pageable
    );
}
