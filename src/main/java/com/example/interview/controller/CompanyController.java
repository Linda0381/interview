package com.example.interview.controller;

import com.example.interview.model.Company;
import com.example.interview.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    
    @Autowired
    private CompanyService companyService;
    
    @PostMapping
    public ResponseEntity<?> createCompany(@RequestBody Company company) {
        Company savedCompany = companyService.save(company);
        return ResponseEntity.ok(savedCompany);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllCompanies() {
        List<Company> companies = companyService.findAll();
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCompanyById(@PathVariable Long id) {
        return companyService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/search")
    public ResponseEntity<?> searchCompanies(@RequestParam String keyword) {
        List<Company> companies = companyService.searchByName(keyword);
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/industry/{industry}")
    public ResponseEntity<?> getCompaniesByIndustry(@PathVariable String industry) {
        List<Company> companies = companyService.findByIndustry(industry);
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/location/{location}")
    public ResponseEntity<?> getCompaniesByLocation(@PathVariable String location) {
        List<Company> companies = companyService.findByLocation(location);
        return ResponseEntity.ok(companies);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long id, @RequestBody Company company) {
        if (!companyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        company.setId(id);
        Company updatedCompany = companyService.update(company);
        return ResponseEntity.ok(updatedCompany);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long id) {
        if (!companyService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        companyService.delete(id);
        return ResponseEntity.ok().build();
    }
}