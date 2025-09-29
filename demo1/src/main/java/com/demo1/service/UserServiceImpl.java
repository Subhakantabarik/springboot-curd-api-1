package com.demo1.service;

import com.demo1.model.User;
import com.demo1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
       return userRepository.findById(id).map(user -> {
           user.setName(updatedUser.getName());
           user.setEmail(updatedUser.getEmail());
           return userRepository.save(user);
       }).orElseThrow();
    }

    @Override
    public User patchUser(Long id, String name) {
        return userRepository.findById(id).map(user -> {
            user.setName(name);
            return userRepository.save(user);
        }).orElseThrow();
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
