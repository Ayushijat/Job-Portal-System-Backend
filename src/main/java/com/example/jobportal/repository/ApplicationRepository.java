package com.example.jobportal.repository;

import com.example.jobportal.model.Application;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ApplicationRepository extends MongoRepository<Application,String> {
    List<Application> findByApplicantEmail(String applicationEmail);
    List<Application> findByRecruiterEmail(String recruiterEmail);
    List<Application> findByJobId(String jobId);

    boolean existsByJobIdAndApplicantEmail(
            String jobId,
            String applicantEmail
    );
}
