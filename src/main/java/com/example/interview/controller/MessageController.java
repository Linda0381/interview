package com.example.interview.controller;

import com.example.interview.model.Message;
import com.example.interview.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    
    @Autowired
    private MessageService messageService;
    
    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody Message message) {
        Message savedMessage = messageService.save(message);
        return ResponseEntity.ok(savedMessage);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllMessages() {
        List<Message> messages = messageService.findAll();
        return ResponseEntity.ok(messages);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getMessageById(@PathVariable Long id) {
        return messageService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/conversation")
    public ResponseEntity<?> getConversation(
            @RequestParam Long senderId,
            @RequestParam Long receiverId) {
        List<Message> messages = messageService.findBySenderIdAndReceiverId(senderId, receiverId);
        return ResponseEntity.ok(messages);
    }
    
    @GetMapping("/unread/{receiverId}")
    public ResponseEntity<?> getUnreadMessages(@PathVariable Long receiverId) {
        List<Message> messages = messageService.findUnreadMessagesByReceiverId(receiverId);
        return ResponseEntity.ok(messages);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMessage(@PathVariable Long id, @RequestBody Message message) {
        if (!messageService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        message.setId(id);
        Message updatedMessage = messageService.update(message);
        return ResponseEntity.ok(updatedMessage);
    }
    
    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        Message message = messageService.markAsRead(id);
        if (message != null) {
            return ResponseEntity.ok(message);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable Long id) {
        if (!messageService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        messageService.delete(id);
        return ResponseEntity.ok().build();
    }
}