package com.example.interview.model;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "resume")
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "job_seeker_id")
    private JobSeeker jobSeeker;
    
    private String selfIntroduction;
    private String educationExperience;
    private String workExperience;
    private String projectExperience;
    private String skills;
    private String certificates;
    private String expectedSalary;
    private String expectedLocation;
    private String expectedJobType;
    private String expectedIndustry;
    
    @OneToMany(mappedBy = "resume", cascade = CascadeType.ALL)
    private List<Application> applications;
    
    private Date createTime;
    private Date updateTime;
}