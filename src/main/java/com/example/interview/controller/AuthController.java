package com.example.interview.controller;

import com.example.interview.model.JobSeeker;
import com.example.interview.model.Recruiter;
import com.example.interview.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    @Qualifier("jobSeekerServiceImpl")
    private UserService<JobSeeker> jobSeekerService;
    
    @Autowired
    @Qualifier("recruiterServiceImpl")
    private UserService<Recruiter> recruiterService;
    
    @PostMapping("/job-seeker/register")
    public ResponseEntity<?> registerJobSeeker(@RequestBody JobSeeker jobSeeker) {
        if (jobSeekerService.existsByUsername(jobSeeker.getUsername())) {
            return ResponseEntity.badRequest().body("用户名已存在");
        }
        if (jobSeekerService.existsByEmail(jobSeeker.getEmail())) {
            return ResponseEntity.badRequest().body("邮箱已被注册");
        }
        JobSeeker savedJobSeeker = jobSeekerService.save(jobSeeker);
        return ResponseEntity.ok(savedJobSeeker);
    }
    
    @PostMapping("/recruiter/register")
    public ResponseEntity<?> registerRecruiter(@RequestBody Recruiter recruiter) {
        if (recruiterService.existsByUsername(recruiter.getUsername())) {
            return ResponseEntity.badRequest().body("用户名已存在");
        }
        if (recruiterService.existsByEmail(recruiter.getEmail())) {
            return ResponseEntity.badRequest().body("邮箱已被注册");
        }
        Recruiter savedRecruiter = recruiterService.save(recruiter);
        return ResponseEntity.ok(savedRecruiter);
    }
    
    @PostMapping("/job-seeker/login")
    public ResponseEntity<?> loginJobSeeker(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        String token = jobSeekerService.login(username, password);
        if (token != null) {
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("userType", "JOB_SEEKER");
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body("用户名或密码错误");
    }
    
    @PostMapping("/recruiter/login")
    public ResponseEntity<?> loginRecruiter(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        String token = recruiterService.login(username, password);
        if (token != null) {
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("userType", "RECRUITER");
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body("用户名或密码错误");
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        // 从token中提取用户信息并执行注销逻辑
        // 实际应用中应该使用JWT等令牌机制
        return ResponseEntity.ok("注销成功");
    }
}