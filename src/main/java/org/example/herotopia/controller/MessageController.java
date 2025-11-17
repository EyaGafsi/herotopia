package org.example.herotopia.controller;

import org.example.herotopia.entity.Message;
import org.example.herotopia.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @PostMapping("/user/{userId}/forum/{forumId}")
    public ResponseEntity<Message> createMessage(
            @PathVariable Long userId,
            @PathVariable Long forumId,
            @RequestBody Message message
    ) {
        return ResponseEntity.ok(messageService.createMessage(userId, forumId, message));
    }

    @GetMapping("/forum/{forumId}")
    public ResponseEntity<List<Message>> getMessagesByForum(@PathVariable Long forumId) {
        return ResponseEntity.ok(messageService.getMessagesByForum(forumId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> getMessageById(@PathVariable Long id) {
        return ResponseEntity.ok(messageService.getMessageById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Message> updateMessage(
            @PathVariable Long id,
            @RequestBody Message updatedMessage
    ) {
        return ResponseEntity.ok(messageService.updateMessage(id, updatedMessage));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.ok("Message deleted successfully");
    }
}