package com.example.lms.service;

import com.example.lms.dto.AuthRequestDto;
import com.example.lms.dto.AuthResponseDto;
import com.example.lms.dto.RegisterRequestDto;

public interface AuthSevice {

    AuthResponseDto login(AuthRequestDto request);

    void userRegister(RegisterRequestDto request);
}
