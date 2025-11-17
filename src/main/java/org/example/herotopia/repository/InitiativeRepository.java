package org.example.herotopia.repository;

import org.example.herotopia.entity.Initiative;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InitiativeRepository extends JpaRepository<Initiative, Long> {
}
