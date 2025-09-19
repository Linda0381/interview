package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Company;
import java.util.List;
import java.util.Optional;

public interface CompanyService {
    Company save(Company company);
    Optional<Company> findById(Long id) throws ResourceNotFoundException;
    List<Company> findAll();
    List<Company> findByIndustry(String industry);
    List<Company> findByLocation(String location);
    List<Company> findByScale(String scale);
    List<Company> searchByName(String keyword);
    Company update(Company company) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
}