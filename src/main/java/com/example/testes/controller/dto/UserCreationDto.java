package com.example.testes.controller.dto;

import com.example.testes.entity.User;

public record UserCreationDto(String name, String email, String username, String password) {

  public User toEntity() {
    return new User(null, name, email, username, password);
  }
}
