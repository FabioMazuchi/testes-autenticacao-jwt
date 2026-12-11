package com.example.testes.controller.dto;

import com.example.testes.entity.User;

public record UserDto(
        Long id,
        String name,
        String email,
        String username
) {

  public static UserDto fromEntity(User user) {
    return new UserDto(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getUsername());
  }
}
