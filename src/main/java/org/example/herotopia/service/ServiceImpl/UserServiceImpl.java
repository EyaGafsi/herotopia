package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Role;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.RoleRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userDao;
    @Autowired
    private RoleRepository roleDao;
    @Autowired
    private PasswordEncoder passwordEncoder;




    @Override
    public User registerNewUser(User user) {
        Role role = roleDao.findById(2L).orElse(null);
        Set<Role> roles=new HashSet<>();
        roles.add(role);
        user.setRoles(roles);
        user = userDao.save(user);
        return user;
    }
    @Override
    public String getEncodedPassword(String password){
        return passwordEncoder.encode(password);
    }
    @Override
    public Page<User> getAllUser(String username, Pageable pageable, String sortBy, String sortOrder) {
        if (username.isEmpty()) {
            if (sortBy != null) {
                switch (sortBy.toLowerCase()) {
                    case "username":
                        return userDao.sortByUsername(pageable, sortOrder);
                    case "nom":
                        return userDao.sortByLastName(pageable, sortOrder);
                    case "prenom":
                        return userDao.sortByFirstName(pageable, sortOrder);
                    case "email":
                        return userDao.sortByEmail(pageable, sortOrder);
                    default:
                        return userDao.sortByUsername(pageable, sortOrder);
                }
            } else {
                return userDao.findAll(pageable);
            }
        } else {
            return userDao.findByUsername(username, pageable);
        }
    }

    @Override
    public User save(User user) {
        if (user.getUserId() == null) {
            userDao.save(user);
            return user;
        } else {
            user.setRoles(user.getRoles());

            userDao.save(user);
            return user;


        }
    }
    @Override
    public void deleteUser(Long id) {
        userDao.deleteById(id);
    }
    @Override
    public User findUsername(String username) {
        Optional<User> userOptional = userDao.findUserWithName(username);
        return userOptional.orElse(null);
    }
    @Override
    public boolean isUserNameUnique(String userName) {
        User existingUser = userDao.findByUsername(userName);
        return existingUser == null;
    }
    @Override
    public boolean isEmailUnique(String email) {
        User existingUser = userDao.findByEmail(email);
        return existingUser==null;
    }
}