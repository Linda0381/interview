package com.example.interview.dao;

import com.example.interview.model.JobSeeker;
import org.springframework.stereotype.Repository;

@Repository
public interface JobSeekerRepository extends UserRepository<JobSeeker> {
    // 可以添加特定于求职者的查询方法
}