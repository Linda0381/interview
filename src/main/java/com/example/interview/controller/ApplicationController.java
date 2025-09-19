package com.example.interview.controller;

import com.example.interview.model.Application;
import com.example.interview.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    
    @Autowired
    private ApplicationService applicationService;
    
    @PostMapping
    public ResponseEntity<?> submitApplication(@RequestBody Application application) {
        // 检查用户是否已经申请过该职位
        if (applicationService.existsByJobSeekerIdAndJobId(
                application.getJobSeeker().getId(), application.getJob().getId())) {
            return ResponseEntity.badRequest().body("您已经申请过该职位");
        }
        Application savedApplication = applicationService.save(application);
        return ResponseEntity.ok(savedApplication);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllApplications() {
        List<Application> applications = applicationService.findAll();
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable Long id) {
        return applicationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/job-seeker/{jobSeekerId}")
    public ResponseEntity<?> getApplicationsByJobSeeker(@PathVariable Long jobSeekerId) {
        List<Application> applications = applicationService.findByJobSeekerId(jobSeekerId);
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/job/{jobId}")
    public ResponseEntity<?> getApplicationsByJob(@PathVariable Long jobId) {
        List<Application> applications = applicationService.findByJobId(jobId);
        return ResponseEntity.ok(applications);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateApplication(@PathVariable Long id, @RequestBody Application application) {
        if (!applicationService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        application.setId(id);
        Application updatedApplication = applicationService.update(application);
        return ResponseEntity.ok(updatedApplication);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateApplicationStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String status = request.get("status");
        Application updatedApplication = applicationService.updateStatus(id, status);
        if (updatedApplication != null) {
            return ResponseEntity.ok(updatedApplication);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable Long id) {
        if (!applicationService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        applicationService.delete(id);
        return ResponseEntity.ok().build();
    }
}