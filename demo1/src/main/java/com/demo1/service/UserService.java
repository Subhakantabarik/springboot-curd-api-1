package com.demo1.service;

import com.demo1.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User updateUser(Long id, User user);
    User patchUser(Long id, String name);
    void deleteUser(Long id);
}
