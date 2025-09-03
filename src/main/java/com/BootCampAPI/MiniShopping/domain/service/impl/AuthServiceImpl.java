package com.BootCampAPI.MiniShopping.domain.service.impl;

import com.BootCampAPI.MiniShopping.domain.dao.RoleDao;
import com.BootCampAPI.MiniShopping.domain.dao.UserDao;
import com.BootCampAPI.MiniShopping.domain.dto.AuthRequestDto;
import com.BootCampAPI.MiniShopping.domain.dto.AuthResponseDto;
import com.BootCampAPI.MiniShopping.domain.dto.RegisterUserDto;
import com.BootCampAPI.MiniShopping.domain.entity.Role;
import com.BootCampAPI.MiniShopping.domain.entity.User;
import com.BootCampAPI.MiniShopping.domain.service.AuthService;
import com.BootCampAPI.MiniShopping.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserDao userDao;
    private final RoleDao roleDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public void register(RegisterUserDto registerDto) {
        if (userDao.existsByUsername(registerDto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userDao.existsByEmail(registerDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role userRole = roleDao.findByRoleName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role not found"));

        User user = new User();
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setEmail(registerDto.getEmail());
        user.setFirstName(registerDto.getFirstName());
        user.setLastName(registerDto.getLastName());
        user.getRoles().add(userRole);

        userDao.save(user);

    }

    @Override
    public AuthResponseDto login(AuthRequestDto request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userDao.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername());

        return new AuthResponseDto(token);
    }
}
