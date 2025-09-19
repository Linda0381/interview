package com.example.interview.service.impl;

import com.example.interview.dao.RecruiterRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Recruiter;
import com.example.interview.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class RecruiterServiceImpl implements UserService<Recruiter> {
    
    @Autowired
    private RecruiterRepository recruiterRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public Recruiter save(Recruiter recruiter) {
        recruiter.setPassword(passwordEncoder.encode(recruiter.getPassword()));
        recruiter.setUserType("RECRUITER");
        recruiter.setStatus("ACTIVE");
        recruiter.setCreateTime(new Date());
        recruiter.setUpdateTime(new Date());
        return recruiterRepository.save(recruiter);
    }
    
    @Override
    public Recruiter findById(Long id) throws ResourceNotFoundException {
        return recruiterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter", "id", id));
    }
    
    @Override
    public Recruiter findByUsername(String username) throws ResourceNotFoundException {
        return recruiterRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter", "username", username));
    }
    
    @Override
    public Recruiter findByEmail(String email) throws ResourceNotFoundException {
        return recruiterRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter", "email", email));
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return recruiterRepository.existsByUsername(username);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return recruiterRepository.existsByEmail(email);
    }
    
    @Override
    public Recruiter update(Recruiter recruiter) throws ResourceNotFoundException {
        findById(recruiter.getId()); // 验证资源存在
        recruiter.setUpdateTime(new Date());
        return recruiterRepository.save(recruiter);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        recruiterRepository.deleteById(id);
    }
    
    @Override
    public String login(String username, String password) {
        try {
            Recruiter recruiter = findByUsername(username);
            if (passwordEncoder.matches(password, recruiter.getPassword())) {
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