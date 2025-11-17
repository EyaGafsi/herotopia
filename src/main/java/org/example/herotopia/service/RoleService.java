package org.example.herotopia.service;

import org.example.herotopia.entity.Role;

public interface RoleService {
    Role createNewRole(Role role);
    Role findByRoleName(String nom);
}