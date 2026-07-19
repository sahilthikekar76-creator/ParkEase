package com.parkease.backend.service.impl;

import com.parkease.backend.dto.LoginRequest;
import com.parkease.backend.dto.LoginResponse;
import com.parkease.backend.dto.RegisterRequest;
import com.parkease.backend.dto.RegisterResponse;
import com.parkease.backend.entity.Role;
import com.parkease.backend.entity.User;
import com.parkease.backend.exception.EmailAlreadyPresentException;
import com.parkease.backend.exception.InvalidCredentialsException;
import com.parkease.backend.exception.UserNotFoundException;
import com.parkease.backend.repository.UserRepository;
import com.parkease.backend.service.JwtService;
import com.parkease.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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
    private final AuthenticationManager authenticationManager;
    private  final JwtService jwtService;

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

    @Override
    public LoginResponse loginUser(LoginRequest request) {
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
        ));
        /*User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new UserNotFoundException("User not found"));
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid Password");
        }*/
        User user=(User)authentication.getPrincipal();
        String jwt=jwtService.generateToken(user);
        return LoginResponse.builder()
                .token(jwt)
                .build();
    }
}
