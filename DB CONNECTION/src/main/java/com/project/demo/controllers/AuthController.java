package com.project.demo.controllers;

import com.project.demo.model.LoginRequest;
import com.project.demo.model.User;
import com.project.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository repository;




    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = repository.findByUsername(request.getUsername());

        if (user == null) {
            return "User not found";
        }

        if (user.getPassword().equals(request.getPassword())) {
            return "SUCCESS";
        }

        return "Invalid password";
    }

    @GetMapping("/user/{username}")
    public User getUser(@PathVariable String username) {
        return repository.findByUsername(username);
    }


    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

    User existing = repository.findByUsername(user.getUsername());

    if (existing != null) {
        return "Username already exists";
    }

    repository.save(user);

    return "SUCCESS";
    }
}
