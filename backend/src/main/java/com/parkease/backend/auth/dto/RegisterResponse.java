package com.parkease.backend.auth.dto;

import com.parkease.backend.user.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RegisterResponse {
    private long id;
    private String name;
    private String email;
    private Role role;
}
