package com.parkease.backend.auth.controller;

import com.parkease.backend.auth.dto.LoginRequest;
import com.parkease.backend.auth.dto.LoginResponse;
import com.parkease.backend.auth.dto.RegisterRequest;
import com.parkease.backend.auth.dto.RegisterResponse;
import com.parkease.backend.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@RequestBody RegisterRequest request){
        RegisterResponse registerResponse= userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerResponse);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse>loginUser(@RequestBody LoginRequest request){
        LoginResponse loginResponse=userService.loginUser(request);
        return ResponseEntity.status(HttpStatus.OK).body(loginResponse);
    }
}
