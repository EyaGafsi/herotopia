package org.example.herotopia.controller;

import org.example.herotopia.entity.Initiative;
import org.example.herotopia.service.InitiativeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/initiatives")
public class InitiativeController {
    @Autowired
    private InitiativeService initiativeService;

    @PostMapping
    public ResponseEntity<Initiative> createInitiative(@RequestBody Initiative initiative) {
        return ResponseEntity.ok(initiativeService.createInitiative(initiative));
    }

    @GetMapping
    public ResponseEntity<List<Initiative>> getAllInitiatives() {
        return ResponseEntity.ok(initiativeService.getAllInitiatives());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Initiative> getInitiativeById(@PathVariable Long id) {
        return ResponseEntity.ok(initiativeService.getInitiativeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Initiative> updateInitiative(
            @PathVariable Long id,
            @RequestBody Initiative initiative
    ) {
        return ResponseEntity.ok(initiativeService.updateInitiative(id, initiative));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInitiative(@PathVariable Long id) {
        initiativeService.deleteInitiative(id);
        return ResponseEntity.ok("Initiative deleted successfully");
    }

    @PostMapping("/{initiativeId}/participants/{userId}")
    public ResponseEntity<Initiative> addParticipant(
            @PathVariable Long initiativeId,
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(initiativeService.addParticipant(initiativeId, userId));
    }

    @DeleteMapping("/{initiativeId}/participants/{userId}")
    public ResponseEntity<Initiative> removeParticipant(
            @PathVariable Long initiativeId,
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(initiativeService.removeParticipant(initiativeId, userId));
    }
}
