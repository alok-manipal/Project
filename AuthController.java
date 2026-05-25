package com.smartcart.product_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcart.product_service.entity.User;
import com.smartcart.product_service.repository.UserRepository;
import com.smartcart.product_service.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Signup API
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        userRepository.save(user);

        return "User registered successfully";
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser =
                userRepository.findByUsername(user.getUsername());

        if (existingUser != null &&
                existingUser.getPassword().equals(user.getPassword())) {

            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid username or password";
    }
}