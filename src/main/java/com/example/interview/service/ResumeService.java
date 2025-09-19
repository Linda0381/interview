package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Resume;
import java.util.List;
import java.util.Optional;

public interface ResumeService {
    Resume save(Resume resume);
    Optional<Resume> findById(Long id) throws ResourceNotFoundException;
    Optional<Resume> findByJobSeekerId(Long jobSeekerId);
    Resume update(Resume resume) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
    List<Resume> findAll();
}