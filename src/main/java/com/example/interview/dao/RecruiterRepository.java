package com.example.interview.dao;

import com.example.interview.model.Recruiter;
import org.springframework.stereotype.Repository;

@Repository
public interface RecruiterRepository extends UserRepository<Recruiter> {
    // 可以添加特定于招聘者的查询方法
}