package com.example.interview.service.impl;

import com.example.interview.dao.JobSeekerRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.JobSeeker;
import com.example.interview.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JobSeekerServiceImpl implements UserService<JobSeeker> {
    
    @Autowired
    private JobSeekerRepository jobSeekerRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public JobSeeker save(JobSeeker jobSeeker) {
        jobSeeker.setPassword(passwordEncoder.encode(jobSeeker.getPassword()));
        jobSeeker.setUserType("JOB_SEEKER");
        jobSeeker.setStatus("ACTIVE");
        jobSeeker.setCreateTime(new Date());
        jobSeeker.setUpdateTime(new Date());
        return jobSeekerRepository.save(jobSeeker);
    }
    
    @Override
    public JobSeeker findById(Long id) throws ResourceNotFoundException {
        return jobSeekerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("JobSeeker", "id", id));
    }
    
    @Override
    public JobSeeker findByUsername(String username) throws ResourceNotFoundException {
        return jobSeekerRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("JobSeeker", "username", username));
    }
    
    @Override
    public JobSeeker findByEmail(String email) throws ResourceNotFoundException {
        return jobSeekerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("JobSeeker", "email", email));
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return jobSeekerRepository.existsByUsername(username);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return jobSeekerRepository.existsByEmail(email);
    }
    
    @Override
    public JobSeeker update(JobSeeker jobSeeker) throws ResourceNotFoundException {
        findById(jobSeeker.getId()); // 验证资源存在
        jobSeeker.setUpdateTime(new Date());
        return jobSeekerRepository.save(jobSeeker);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        jobSeekerRepository.deleteById(id);
    }
    
    @Override
    public String login(String username, String password) {
        try {
            JobSeeker jobSeeker = findByUsername(username);
            if (passwordEncoder.matches(password, jobSeeker.getPassword())) {
                // 这里可以生成JWT令牌，简化实现
                return "token_for_" + username;
            }
        } catch (ResourceNotFoundException e) {
            // 用户不存在
        }
        return null;
    }
    
    @Override
    public void logout(String token) {
        // 实现注销逻辑，例如清除令牌
    }
}