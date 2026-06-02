package com.hydrohub.Hydrohub.dto;

import com.hydrohub.Hydrohub.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;
}

