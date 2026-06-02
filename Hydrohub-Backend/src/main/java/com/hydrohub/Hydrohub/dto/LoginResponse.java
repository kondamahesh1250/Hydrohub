package com.hydrohub.Hydrohub.dto;

import com.hydrohub.Hydrohub.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private Long id;
    private String name;
    private String email;
    private Role role;
}

