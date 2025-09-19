package com.example.interview.dao;

import com.example.interview.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByTitleContainingOrDescriptionContainingOrRequirementsContaining(String keyword1, String keyword2, String keyword3);
    List<Job> findByCompanyId(Long companyId);
    List<Job> findByRecruiterId(Long recruiterId);
    List<Job> findByLocation(String location);
    List<Job> findByJobType(String jobType);
    List<Job> findByExperience(String experience);
    List<Job> findByEducation(String education);
    List<Job> findByStatus(String status);
}