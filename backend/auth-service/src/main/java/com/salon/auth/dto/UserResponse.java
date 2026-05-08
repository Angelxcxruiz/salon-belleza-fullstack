package com.salon.auth.dto;

import com.salon.auth.model.Role;
import com.salon.auth.model.User;

public record UserResponse(Long id, String name, String email, Role role) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}
