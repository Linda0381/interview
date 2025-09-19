package com.example.interview.service;

import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Message;
import java.util.List;
import java.util.Optional;

public interface MessageService {
    Message save(Message message);
    Optional<Message> findById(Long id) throws ResourceNotFoundException;
    List<Message> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
    List<Message> findUnreadMessagesByReceiverId(Long receiverId);
    List<Message> findByJobId(Long jobId);
    List<Message> findByApplicationId(Long applicationId);
    Message update(Message message) throws ResourceNotFoundException;
    void delete(Long id) throws ResourceNotFoundException;
    Message markAsRead(Long id) throws ResourceNotFoundException;
    List<Message> findAll();
}