package com.example.interview.service.impl;

import com.example.interview.dao.ApplicationRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Application;
import com.example.interview.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationServiceImpl implements ApplicationService {
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Override
    public Application save(Application application) {
        application.setStatus("PENDING");
        application.setApplicationTime(new Date());
        application.setLastUpdateTime(new Date());
        return applicationRepository.save(application);
    }
    
    @Override
    public Optional<Application> findById(Long id) throws ResourceNotFoundException {
        return applicationRepository.findById(id);
    }
    
    @Override
    public List<Application> findByJobSeekerId(Long jobSeekerId) {
        return applicationRepository.findByJobSeekerId(jobSeekerId);
    }
    
    @Override
    public List<Application> findByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }
    
    @Override
    public List<Application> findByStatus(String status) {
        return applicationRepository.findByStatus(status);
    }
    
    @Override
    public boolean existsByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId) {
        return !applicationRepository.findByJobSeekerIdAndJobId(jobSeekerId, jobId).isEmpty();
    }
    
    @Override
    public Application update(Application application) throws ResourceNotFoundException {
        findById(application.getId()); // 验证资源存在
        application.setLastUpdateTime(new Date());
        return applicationRepository.save(application);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        applicationRepository.deleteById(id);
    }
    
    @Override
    public Application updateStatus(Long id, String status) throws ResourceNotFoundException {
        Application application = findById(id).get();
        application.setStatus(status);
        application.setLastUpdateTime(new Date());
        return applicationRepository.save(application);
    }
    
    @Override
    public List<Application> findAll() {
        return applicationRepository.findAll();
    }
}