package com.shubham.online_job_traning.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.shubham.online_job_traning.model.User;
import com.shubham.online_job_traning.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 1️⃣ REGISTER USER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    // 2️⃣ GET ALL USERS
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 3️⃣ LOGIN USER
    /*@PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> foundUser =
                userRepository.findByEmailAndPassword(
                        user.getEmail(),
                        user.getPassword()
                );

        if (foundUser.isPresent()) {
            return "Login successful";
        } else {
            return "Invalid email or password";
        }
    }*/
}
