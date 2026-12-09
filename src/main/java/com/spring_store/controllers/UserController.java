package com.spring_store.controllers;

import com.spring_store.UserRepository;
import com.spring_store.entities.User;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class UserController {
    private final UserRepository userRepository;

    @GetMapping("/users")
    public Iterable<User> getAllUsers(){

        return userRepository.findAll();
    }
}
