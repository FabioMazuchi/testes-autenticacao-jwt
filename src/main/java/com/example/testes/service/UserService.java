package com.example.testes.service;

import com.example.testes.entity.User;
import com.example.testes.repository.UserRepository;
import com.example.testes.service.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

  private final UserRepository userRepository;

  @Autowired
  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User create(User user) {
    return userRepository.save(user);
  }

  public List<User> getAll() {
    return userRepository.findAll();
  }

  public User getById(Long id) throws UserNotFoundException {
    return userRepository.findById(id).
            orElseThrow(UserNotFoundException::new);
  }

  public User deleteById(Long id) throws UserNotFoundException {
    User user = getById(id);
    userRepository.delete(user);
    return user;
  }
}
