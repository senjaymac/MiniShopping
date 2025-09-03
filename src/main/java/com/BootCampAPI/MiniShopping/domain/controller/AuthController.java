package com.BootCampAPI.MiniShopping.domain.controller;

import com.BootCampAPI.MiniShopping.domain.dto.AuthRequestDto;
import com.BootCampAPI.MiniShopping.domain.dto.AuthResponseDto;
import com.BootCampAPI.MiniShopping.domain.dto.RegisterUserDto;
import com.BootCampAPI.MiniShopping.domain.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterUserDto registerDto) {
        authService.register(registerDto);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody AuthRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
