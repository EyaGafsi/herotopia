package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Role;
import org.example.herotopia.repository.RoleRepository;
import org.example.herotopia.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleDao;
    @Override
    public Role createNewRole(Role role) {
        return roleDao.save(role);
    }
    @Override
    public Role findByRoleName(String nom) {
        return roleDao.findByRoleName(nom);
    }

}