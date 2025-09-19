package com.example.interview.service.impl;

import com.example.interview.dao.CompanyRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Company;
import com.example.interview.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    @Override
    public Company save(Company company) {
        company.setCreateTime(new Date());
        company.setUpdateTime(new Date());
        return companyRepository.save(company);
    }
    
    @Override
    public Optional<Company> findById(Long id) throws ResourceNotFoundException {
        return companyRepository.findById(id);
    }
    
    @Override
    public List<Company> findAll() {
        return companyRepository.findAll();
    }
    
    @Override
    public List<Company> findByIndustry(String industry) {
        return companyRepository.findByIndustry(industry);
    }
    
    @Override
    public List<Company> findByLocation(String location) {
        return companyRepository.findByLocation(location);
    }
    
    @Override
    public List<Company> findByScale(String scale) {
        return companyRepository.findByScale(scale);
    }
    
    @Override
    public List<Company> searchByName(String keyword) {
        return companyRepository.findByCompanyNameContaining(keyword);
    }
    
    @Override
    public Company update(Company company) throws ResourceNotFoundException {
        findById(company.getId()); // 验证资源存在
        company.setUpdateTime(new Date());
        return companyRepository.save(company);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        companyRepository.deleteById(id);
    }
}