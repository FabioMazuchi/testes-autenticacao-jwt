package com.example.testes.controller;

import com.example.testes.controller.dto.AuthDto;
import com.example.testes.controller.dto.TokenDto;
import com.example.testes.controller.dto.UserCreationDto;
import com.example.testes.controller.dto.UserDto;
import com.example.testes.service.TokenService;
import com.example.testes.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final TokenService tokenService;
  private final UserService userService;

  public AuthController(AuthenticationManager authenticationManager, TokenService tokenService, UserService userService) {
    this.authenticationManager = authenticationManager;
    this.tokenService = tokenService;
    this.userService = userService;
  }

  @PostMapping("/cadastrar")
  @ResponseStatus(HttpStatus.CREATED)
  public UserDto create(@RequestBody UserCreationDto userCreationDto) {
    return UserDto.fromEntity(
            userService.create(userCreationDto.toEntity())
    );
  }

  @PostMapping("/login")
  public TokenDto login(@RequestBody AuthDto authDto) {
    UsernamePasswordAuthenticationToken usernamePasswordAuth = new UsernamePasswordAuthenticationToken(authDto.username(), authDto.password());

    Authentication auth =  authenticationManager.authenticate(usernamePasswordAuth);
    String token = tokenService.generateToken(auth.getName());

    return new TokenDto(token);
  }
}
