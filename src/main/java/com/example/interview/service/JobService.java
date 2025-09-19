package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Job;
import java.util.List;
import java.util.Optional;

public interface JobService {
    Job save(Job job);
    Job findById(Long id) throws ResourceNotFoundException;
    List<Job> findAll();
    List<Job> searchByKeyword(String keyword);
    List<Job> findByCompanyId(Long companyId);
    List<Job> findByRecruiterId(Long recruiterId);
    List<Job> findByLocation(String location);
    List<Job> findByJobType(String jobType);
    List<Job> findByExperience(String experience);
    List<Job> findByEducation(String education);
    Job update(Job job) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
    List<Job> filterJobs(String location, String jobType, String experience, String education);
}