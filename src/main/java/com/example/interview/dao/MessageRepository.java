package com.example.interview.dao;

import com.example.interview.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
    List<Message> findByReceiverIdAndStatus(Long receiverId, String status);
    List<Message> findByJobId(Long jobId);
    List<Message> findByApplicationId(Long applicationId);
}