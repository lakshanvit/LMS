package com.example.lms.dto;

import com.example.lms.entity.Role;
import lombok.Data;

@Data
public class RegisterRequestDto {
    private String username;
    private String password;
    private String email;
    private Role role; // Enum: ADMIN, STUDENT, etc.
}
