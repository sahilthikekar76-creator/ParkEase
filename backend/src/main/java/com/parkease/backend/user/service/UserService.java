package com.parkease.backend.user.service;

import com.parkease.backend.auth.dto.LoginRequest;
import com.parkease.backend.auth.dto.LoginResponse;
import com.parkease.backend.auth.dto.RegisterRequest;
import com.parkease.backend.auth.dto.RegisterResponse;

public interface UserService {
    RegisterResponse registerUser(RegisterRequest request);
    LoginResponse loginUser(LoginRequest request);
}
