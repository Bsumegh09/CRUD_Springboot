package com.apitest.pack.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.apitest.pack.model.User;
import com.apitest.pack.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*") // allows testing from Postman/front end
public class UserController {
  private final UserService userservice;
  public UserController(UserService userservice)
  {
	  this.userservice=userservice;
  }
  @PostMapping // no extra path here
  public User create(@RequestBody User user) {
      return userservice.createNew(user);
  }
  @GetMapping("/")
  public String home()
  {
	  return "Hello";
  }
  @GetMapping
  public List<User> getAll()
  {
	  return userservice.getAll();
  }
  @GetMapping("/{id}")
  public User getbyid(@PathVariable Long id)
  {
	  return userservice.getById(id);
  }
//  @PostMapping
//  public User create(@RequestBody User user)
//  {
//	  return userservice.createNew(user);
//  }
  @DeleteMapping("/{id}")
  public String delete(@PathVariable Long id) {
      return userservice.deleteUser(id);
  }
}
