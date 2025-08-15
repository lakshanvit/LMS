package com.example.lms.controller;

import com.example.lms.dto.AuthRequestDto;
import com.example.lms.dto.AuthResponseDto;
import com.example.lms.dto.RegisterRequestDto;
import com.example.lms.service.AuthSevice;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthSevice authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody AuthRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDto request){
        authService.userRegister(request);
        return ResponseEntity.ok("User registered Successfully");
    }
}
