package com.example.interview.dao;

import com.example.interview.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobSeekerId(Long jobSeekerId);
    List<Application> findByJobId(Long jobId);
    List<Application> findByStatus(String status);
    List<Application> findByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId);
}