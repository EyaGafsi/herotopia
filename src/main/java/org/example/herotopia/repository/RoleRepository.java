package org.example.herotopia.repository;

import org.example.herotopia.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface RoleRepository extends JpaRepository<Role, Long> {
    @Query(" select u from Role u where u.name = ?1")
    Role findByRoleName(String nom);
}