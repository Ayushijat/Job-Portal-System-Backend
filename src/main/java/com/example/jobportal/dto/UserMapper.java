package com.example.jobportal.dto;

import com.example.jobportal.model.User;

public class UserMapper {
    public static UserResponse toResponse(User user){
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}
