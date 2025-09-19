package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Application;
import java.util.List;
import java.util.Optional;

public interface ApplicationService {
    Application save(Application application);
    Optional<Application> findById(Long id) throws ResourceNotFoundException;
    List<Application> findByJobSeekerId(Long jobSeekerId);
    List<Application> findByJobId(Long jobId);
    List<Application> findByStatus(String status);
    boolean existsByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId);
    Application update(Application application) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
    Application updateStatus(Long id, String status) throws ResourceNotFoundException;
    List<Application> findAll();
}