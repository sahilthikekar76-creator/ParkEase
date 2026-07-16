package com.parkease.backend.service;

import com.parkease.backend.dto.RegisterRequest;
import com.parkease.backend.dto.RegisterResponse;

public interface UserService {
    RegisterResponse registerUser(RegisterRequest request);
}
