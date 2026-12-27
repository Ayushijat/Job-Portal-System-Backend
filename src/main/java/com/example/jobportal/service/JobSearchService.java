package com.example.jobportal.service;

import com.example.jobportal.dto.JobMapper;
import com.example.jobportal.dto.JobResponse;
import com.example.jobportal.model.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.data.domain.*;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@Service
public class JobSearchService {

    private final MongoTemplate mongoTemplate;

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("createdAt","updatedAt","title","company");

    public JobSearchService(MongoTemplate mongoTemplate){
        this.mongoTemplate=mongoTemplate;
    }

    public Page<JobResponse> searchJobs(
            String keyword,
            String location,
            String jobType,
            String experience,
            int page,
            int size,
            String sortBy,
            String direction){

        if(!ALLOWED_SORT_FIELDS.contains(sortBy)){
            throw new IllegalArgumentException("Invalid sort field");
        }

        Sort.Direction sortDirection=
                direction.equalsIgnoreCase("asc")
                ?Sort.Direction.ASC:Sort.Direction.DESC;

        Pageable pageable = PageRequest.of(page,size,Sort.by(sortDirection,sortBy));

        Query query = new Query();

        List<Criteria> filters = new ArrayList<>();


        if (keyword != null && !keyword.isBlank()) {
           String pattern = Pattern.quote(keyword.trim());

           filters.add(new Criteria().orOperator(
                   Criteria.where("title").regex(pattern,"i"),
                   Criteria.where("company").regex(pattern,"i"),
                   Criteria.where("skills").regex(pattern,"i")
           ));


        }

        if(location!=null && !location.isBlank()){
            filters.add(Criteria.where("location").regex("^"+Pattern.quote(location.trim())+"$","i"));

        }

        if(jobType!=null && !jobType.isBlank()){
            filters.add(Criteria.where("jobType").regex("^"+ Pattern.quote(jobType.trim())+"$","i"));

        }

        if(experience!=null && !experience.isBlank()){
            filters.add(Criteria.where("experience").regex("^"+Pattern.quote(experience.trim())+"$","i"));
        }

        if(!filters.isEmpty()){
            query.addCriteria(new Criteria().andOperator(
                    filters.toArray(new Criteria[0])
            ));

        }
        long total = mongoTemplate.count(query,Job.class);

        query.with(pageable);

        List<JobResponse> jobs = mongoTemplate.find(query,Job.class)
                .stream()
                .map(JobMapper::toResponse)
                .toList();

        return new PageImpl<>(jobs,pageable,total);
    }
}
