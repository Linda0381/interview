package com.example.interview.model;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "user")
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String password;
    private String email;
    private String phone;
    private String name;
    private String avatar;
    private String userType; // JOB_SEEKER or RECRUITER
    private String status;
    
    private Date createTime;
    private Date updateTime;
}