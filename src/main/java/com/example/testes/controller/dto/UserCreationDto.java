package com.example.testes.controller.dto;

import com.example.testes.entity.User;

public record UserCreationDto(String name, String email) {

  public User toEntity() {
    return new User(null, name, email);
  }
}
