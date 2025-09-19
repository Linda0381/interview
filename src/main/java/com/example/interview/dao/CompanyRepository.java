package com.example.interview.dao;

import com.example.interview.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    List<Company> findByIndustry(String industry);
    List<Company> findByLocation(String location);
    List<Company> findByScale(String scale);
    List<Company> findByCompanyNameContaining(String keyword);
}