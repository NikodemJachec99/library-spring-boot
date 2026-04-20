package edu.bi.springdemo.dto;

import edu.bi.springdemo.entity.User;
import edu.bi.springdemo.entity.UserRole;

public record UserResponseDTO(Long id, String username, UserRole role) {

    public static UserResponseDTO fromEntity(User user) {
        return new UserResponseDTO(user.getId(), user.getUsername(), user.getRole());
    }
}
