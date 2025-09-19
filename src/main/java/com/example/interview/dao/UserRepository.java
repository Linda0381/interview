package com.example.interview.dao;

import com.example.interview.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository<T extends User> extends JpaRepository<T, Long> {
    Optional<T> findByUsername(String username);
    Optional<T> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}