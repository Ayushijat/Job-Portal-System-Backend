package com.example.jobportal.service;

import com.example.jobportal.model.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(String id);
    User updateUser(String id,User user);
    void deleteUser(String id);

    User registerUser(User user);
}
