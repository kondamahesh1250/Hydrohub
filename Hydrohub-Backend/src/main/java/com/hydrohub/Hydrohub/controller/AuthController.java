package com.hydrohub.Hydrohub.controller;

import com.hydrohub.Hydrohub.dto.LoginRequest;
import com.hydrohub.Hydrohub.dto.LoginResponse;
import com.hydrohub.Hydrohub.dto.RegisterRequest;
import com.hydrohub.Hydrohub.entity.User;
import com.hydrohub.Hydrohub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        return service.login(req);
    }
}

