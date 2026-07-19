package com.parkease.backend.dto;

import com.parkease.backend.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class LoginResponse {
    /*private long id;
    private String name;
    private String email;
    private Role role;*/
    private String token;
}
