package com.parkease.backend.service.impl;

import com.parkease.backend.dto.RegisterRequest;
import com.parkease.backend.dto.RegisterResponse;
import com.parkease.backend.entity.Role;
import com.parkease.backend.entity.User;
import com.parkease.backend.exception.EmailAlreadyPresentException;
import com.parkease.backend.repository.UserRepository;
import com.parkease.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

//instead og maling parameterizes constructor for constructor injecttion
//we can use @RequiredArgsConstructor it does work automatically
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public RegisterResponse registerUser(RegisterRequest request) {
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new EmailAlreadyPresentException("Email alreday exists");
        }
        User user=User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .build();
        User savedUser=userRepository.save(user);
        return RegisterResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();
    }
}
