package com.example.testes.controller;

import com.example.testes.controller.dto.UserCreationDto;
import com.example.testes.controller.dto.UserDto;
import com.example.testes.service.UserService;
import com.example.testes.service.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

  private final UserService userService;

  @Autowired
  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public UserDto create(@RequestBody UserCreationDto userCreationDto) {
    return UserDto.fromEntity(
            userService.create(userCreationDto.toEntity())
    );
  }

  @GetMapping
  public List<UserDto> getAll() {
    return userService.getAll()
            .stream()
            .map(UserDto::fromEntity).toList();
  }

  @GetMapping("/{id}")
  public UserDto getOne(@PathVariable Long id) throws UserNotFoundException {
    return UserDto.fromEntity(
            userService.getById(id));
  }

  @DeleteMapping("/{id}")
  public UserDto delete(@PathVariable Long id) throws UserNotFoundException {
    return UserDto.fromEntity(
            userService.deleteById(id));
  }
}
