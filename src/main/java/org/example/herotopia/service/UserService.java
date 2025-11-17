package org.example.herotopia.service;

import org.example.herotopia.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User registerNewUser(User user);
    Page<User> getAllUser(String username, Pageable pageable, String sortBy, String sortOrder);
    User save(User user);
    void deleteUser(Long id);
    User findUsername(String username);
    String getEncodedPassword(String password);
    boolean isEmailUnique(String email) ;
    boolean isUserNameUnique(String userName);
}