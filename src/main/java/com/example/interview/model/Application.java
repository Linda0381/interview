package com.example.interview.model;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "application")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;
    
    @ManyToOne
    @JoinColumn(name = "job_seeker_id")
    private JobSeeker jobSeeker;
    
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;
    
    private String status; // PENDING, REVIEWED, INTERVIEW, REJECTED, OFFERED, ACCEPTED, DECLINED
    private String coverLetter;
    private Date applicationTime;
    private Date lastUpdateTime;
    private String notes;
}