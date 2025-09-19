package com.example.interview.service.impl;

import com.example.interview.dao.MessageRepository;
import com.example.interview.exception.ResourceNotFoundException;
import com.example.interview.model.Message;
import com.example.interview.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class MessageServiceImpl implements MessageService {
    
    @Autowired
    private MessageRepository messageRepository;
    
    @Override
    public Message save(Message message) {
        message.setSendTime(new Date());
        message.setStatus("UNREAD");
        return messageRepository.save(message);
    }

    @Override
    public Optional<Message> findById(Long id) throws ResourceNotFoundException {
        return messageRepository.findById(id);
    }

    @Override
    public List<Message> findBySenderIdAndReceiverId(Long senderId, Long receiverId) {
        return messageRepository.findBySenderIdAndReceiverId(senderId, receiverId);
    }
    
    @Override
    public List<Message> findUnreadMessagesByReceiverId(Long receiverId) {
        return messageRepository.findByReceiverIdAndStatus(receiverId, "UNREAD");
    }
    
    @Override
    public List<Message> findByJobId(Long jobId) {
        return messageRepository.findByJobId(jobId);
    }
    
    @Override
    public List<Message> findByApplicationId(Long applicationId) {
        return messageRepository.findByApplicationId(applicationId);
    }
    
    @Override
    public Message update(Message message) throws ResourceNotFoundException {
        findById(message.getId()); // 验证资源存在
        return messageRepository.save(message);
    }
    
    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        findById(id); // 验证资源存在
        messageRepository.deleteById(id);
    }
    
    @Override
    public Message markAsRead(Long id) throws ResourceNotFoundException {
        Message message = findById(id).get();
        message.setStatus("READ");
        return messageRepository.save(message);
    }

    @Override
    public List<Message> findAll() {
        return messageRepository.findAll();
    }
}