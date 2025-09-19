package com.example.interview.service.impl;

import com.example.interview.dao.ResumeRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Resume;
import com.example.interview.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ResumeServiceImpl implements ResumeService {
    
    @Autowired
    private ResumeRepository resumeRepository;
    
    @Override
    public Resume save(Resume resume) {
        resume.setCreateTime(new Date());
        resume.setUpdateTime(new Date());
        return resumeRepository.save(resume);
    }
    
    @Override
    public Optional<Resume> findById(Long id) throws ResourceNotFoundException {
        return resumeRepository.findById(id);
    }
    
    @Override
    public Optional<Resume> findByJobSeekerId(Long jobSeekerId) {
        return resumeRepository.findByJobSeekerId(jobSeekerId);
    }
    
    @Override
    public Resume update(Resume resume) throws ResourceNotFoundException {
        findById(resume.getId()); // 验证资源存在
        resume.setUpdateTime(new Date());
        return resumeRepository.save(resume);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        resumeRepository.deleteById(id);
    }
    
    @Override
    public List<Resume> findAll() {
        return resumeRepository.findAll();
    }
}