package org.example.herotopia.controller;

import org.example.herotopia.entity.Forum;
import org.example.herotopia.service.ForumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forums")
public class ForumController {
    @Autowired
    private ForumService forumService;

    @PostMapping
    public ResponseEntity<Forum> createForum(@RequestBody Forum forum) {
        return ResponseEntity.ok(forumService.createForum(forum));
    }

    @GetMapping
    public ResponseEntity<List<Forum>> getAllForums() {
        return ResponseEntity.ok(forumService.getAllForums());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Forum> getForumById(@PathVariable Long id) {
        return ResponseEntity.ok(forumService.getForumById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Forum> updateForum(
            @PathVariable Long id,
            @RequestBody Forum forum
    ) {
        return ResponseEntity.ok(forumService.updateForum(id, forum));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteForum(@PathVariable Long id) {
        forumService.deleteForum(id);
        return ResponseEntity.ok("Forum deleted successfully");
    }


    @PostMapping("/{forumId}/users/{userId}")
    public ResponseEntity<Forum> addUser(
            @PathVariable Long forumId,
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(forumService.addUserToForum(forumId, userId));
    }

    @DeleteMapping("/{forumId}/users/{userId}")
    public ResponseEntity<Forum> removeUser(
            @PathVariable Long forumId,
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(forumService.removeUserFromForum(forumId, userId));
    }
}