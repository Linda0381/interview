package com.example.interview.controller;

import com.example.interview.model.Job;
import com.example.interview.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    @PostMapping
    public ResponseEntity<?> createJob(@RequestBody Job job) {
        Job savedJob = jobService.save(job);
        return ResponseEntity.ok(savedJob);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllJobs() {
        List<Job> jobs = jobService.findAll();
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getJobById(@PathVariable Long id) {
        ResponseEntity response = new ResponseEntity(jobService.findById(id), HttpStatus.OK);
        return response;
    }
    
    @GetMapping("/search")
    public ResponseEntity<?> searchJobs(@RequestParam String keyword) {
        List<Job> jobs = jobService.searchByKeyword(keyword);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/filter")
    public ResponseEntity<?> filterJobs(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String experience,
            @RequestParam(required = false) String education) {
        List<Job> jobs = jobService.filterJobs(location, jobType, experience, education);
        return ResponseEntity.ok(jobs);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Job job) {
        if (jobService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        job.setId(id);
        Job updatedJob = jobService.update(job);
        return ResponseEntity.ok(updatedJob);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
        if (jobService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        jobService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/company/{companyId}")
    public ResponseEntity<?> getJobsByCompany(@PathVariable Long companyId) {
        List<Job> jobs = jobService.findByCompanyId(companyId);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<?> getJobsByRecruiter(@PathVariable Long recruiterId) {
        List<Job> jobs = jobService.findByRecruiterId(recruiterId);
        return ResponseEntity.ok(jobs);
    }
}