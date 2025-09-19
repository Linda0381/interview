package com.example.interview.service.impl;

import com.example.interview.dao.JobRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Job;
import com.example.interview.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {
    
    @Autowired
    private JobRepository jobRepository;
    
    @Override
    public Job save(Job job) {
        job.setCreateTime(new Date());
        job.setUpdateTime(new Date());
        return jobRepository.save(job);
    }
    
    @Override
    public Job findById(Long id) throws ResourceNotFoundException {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job", "id", id));
    }
    
    @Override
    public List<Job> findAll() {
        return jobRepository.findAll();
    }
    
    @Override
    public List<Job> findByCompanyId(Long companyId) {
        return jobRepository.findByCompanyId(companyId);
    }
    
    @Override
    public List<Job> findByRecruiterId(Long recruiterId) {
        return jobRepository.findByRecruiterId(recruiterId);
    }
    
    @Override
    public List<Job> searchByKeyword(String keyword) {
        return jobRepository.findByTitleContainingOrDescriptionContainingOrRequirementsContaining(keyword, keyword, keyword);
    }
    
    @Override
    public List<Job> findByLocation(String location) {
        return jobRepository.findByLocation(location);
    }
    
    @Override
    public List<Job> findByJobType(String jobType) {
        return jobRepository.findByJobType(jobType);
    }
    
    @Override
    public List<Job> findByExperience(String experience) {
        return jobRepository.findByExperience(experience);
    }
    
    @Override
    public List<Job> findByEducation(String education) {
        return jobRepository.findByEducation(education);
    }
    
    @Override
    public Job update(Job job) throws ResourceNotFoundException {
        findById(job.getId()); // 验证资源存在
        return jobRepository.save(job);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        jobRepository.deleteById(id);
    }
    
    @Override
    public List<Job> filterJobs(String location, String jobType, String experience, String education) {
        // 根据非空参数构建过滤条件
        if (location != null && jobType != null && experience != null && education != null) {
            // 使用Stream API手动过滤
            return jobRepository.findAll().stream()
                    .filter(job -> job.getLocation().equals(location) && 
                            job.getJobType().equals(jobType) && 
                            job.getExperience().equals(experience) && 
                            job.getEducation().equals(education))
                    .collect(Collectors.toList());
        }
        return jobRepository.findAll();
    }
}