package org.example.herotopia.service;

import org.example.herotopia.entity.Initiative;
import org.example.herotopia.entity.User;

import java.util.List;

public interface InitiativeService {
    Initiative createInitiative(Initiative initiative);
     List<Initiative> getAllInitiatives() ;
     Initiative getInitiativeById(Long id);
     Initiative updateInitiative(Long id, Initiative initiative) ;

     void deleteInitiative(Long id) ;

     Initiative addParticipant(Long initiativeId, Long userId);

     Initiative removeParticipant(Long initiativeId, Long userId) ;
}
