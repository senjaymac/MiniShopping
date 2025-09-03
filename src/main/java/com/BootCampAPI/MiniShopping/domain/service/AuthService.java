package com.BootCampAPI.MiniShopping.domain.service;

import com.BootCampAPI.MiniShopping.domain.dto.AuthRequestDto;
import com.BootCampAPI.MiniShopping.domain.dto.AuthResponseDto;
import com.BootCampAPI.MiniShopping.domain.dto.RegisterUserDto;

public interface AuthService {
    void register(RegisterUserDto registerDto);
    AuthResponseDto login(AuthRequestDto request);
}
