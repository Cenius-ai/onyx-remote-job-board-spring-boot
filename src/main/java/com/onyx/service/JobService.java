package com.onyx.service;

import com.onyx.model.Job;
import com.onyx.repository.JobRepository;
import com.onyx.specification.JobSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Page<Job> findJobs(String search, String skill, Boolean remoteOnly, int page, int size) {
        Specification<Job> spec = JobSpecification.withFilters(search, skill, remoteOnly);
        return jobRepository.findAll(spec,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "datePosted")));
    }

    public Optional<Job> findById(Long id) {
        return jobRepository.findById(id);
    }

    public List<String> getAllDistinctSkills() {
        return JobSpecification.extractDistinctSkills(jobRepository.findAll());
    }

    public long count() {
        return jobRepository.count();
    }
}
