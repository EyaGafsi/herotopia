package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Initiative;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.InitiativeRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.InitiativeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class InitiativeServiceImpl implements InitiativeService {
@Autowired
    private InitiativeRepository initiativeRepository;
@Autowired
    private  UserRepository userRepository;
    public Initiative createInitiative(Initiative initiative) {
        return initiativeRepository.save(initiative);
    }
public List<Initiative> getAllInitiatives() {
        return initiativeRepository.findAll();
    }

    public Initiative getInitiativeById(Long id) {
        return initiativeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Initiative not found"));
    }

    public Initiative updateInitiative(Long id, Initiative initiative) {
        Initiative existing = getInitiativeById(id);

        existing.setName(initiative.getName());
        existing.setType(initiative.getType());
        existing.setDescription(initiative.getDescription());
        existing.setLocation(initiative.getLocation());
        existing.setDate(initiative.getDate());

        return initiativeRepository.save(existing);
    }

    public void deleteInitiative(Long id) {
        initiativeRepository.deleteById(id);
    }

    public Initiative addParticipant(Long initiativeId, Long userId) {
        Initiative initiative = getInitiativeById(initiativeId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        initiative.getParticipants().add(user);
        return initiativeRepository.save(initiative);
    }

    public Initiative removeParticipant(Long initiativeId, Long userId) {
        Initiative initiative = getInitiativeById(initiativeId);

        initiative.getParticipants().removeIf(u -> u.getUserId().equals(userId));
        return initiativeRepository.save(initiative);
    }
}
