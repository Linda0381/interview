package com.example.interview.controller;

import com.example.interview.model.Resume;
import com.example.interview.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
    
    @Autowired
    private ResumeService resumeService;
    
    @PostMapping
    public ResponseEntity<?> createResume(@RequestBody Resume resume) {
        Resume savedResume = resumeService.save(resume);
        return ResponseEntity.ok(savedResume);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getResumeById(@PathVariable Long id) {
        return resumeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/job-seeker/{jobSeekerId}")
    public ResponseEntity<?> getResumeByJobSeeker(@PathVariable Long jobSeekerId) {
        return resumeService.findByJobSeekerId(jobSeekerId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateResume(@PathVariable Long id, @RequestBody Resume resume) {
        if (!resumeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        resume.setId(id);
        Resume updatedResume = resumeService.update(resume);
        return ResponseEntity.ok(updatedResume);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResume(@PathVariable Long id) {
        if (!resumeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        resumeService.delete(id);
        return ResponseEntity.ok().build();
    }
}