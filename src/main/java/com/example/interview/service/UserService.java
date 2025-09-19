package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.User;

public interface UserService<T extends User> {
    T save(T user);
    T findById(Long id) throws ResourceNotFoundException;
    T findByUsername(String username) throws ResourceNotFoundException;
    T findByEmail(String email) throws ResourceNotFoundException;
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    T update(T user) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
    String login(String username, String password);
    void logout(String token);
}