package org.example.taskmanagement.controller;

import org.example.taskmanagement.dtos.LoginDTO;
import org.example.taskmanagement.dtos.RegisterDTO;
import org.example.taskmanagement.entity.User;
import org.example.taskmanagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/v1/register")
    private ResponseEntity<User> register(@RequestBody RegisterDTO registerDTO) {
        User user = authService.registerUser(registerDTO.getUsername(),registerDTO.getEmail(),registerDTO.getPassword());
        return ResponseEntity.ok(user);
    }

    @PostMapping("/v1/login")
    private ResponseEntity<User> login(@RequestBody LoginDTO loginDTO) {

    }

}
