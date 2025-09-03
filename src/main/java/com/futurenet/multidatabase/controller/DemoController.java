package com.futurenet.multidatabase.controller;

import com.futurenet.multidatabase.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class DemoController {
  private final UserService userService;

  @GetMapping("/users")
  public Object getAllUsers() {
    return userService.getAllUsers();
  }

  @GetMapping("/user/{userId}")
  public Object getUserById(@PathVariable("userId") Long userId) {
    return userService.getUserByUserId(userId);
  }
}
