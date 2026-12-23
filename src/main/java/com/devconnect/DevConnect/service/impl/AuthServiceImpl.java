package com.devconnect.DevConnect.service.impl;

import java.util.*;

import com.devconnect.DevConnect.dto.auth.AuthResponseDTO;
import com.devconnect.DevConnect.dto.auth.LoginRequestDTO;
import com.devconnect.DevConnect.dto.auth.RegisterRequestDTO;
import com.devconnect.DevConnect.exception.EmailAlreadyExistsException;
import com.devconnect.DevConnect.exception.InvalidCredentialsException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.User;
import com.devconnect.DevConnect.model.UserRole;
import com.devconnect.DevConnect.repository.UserRepository;
import com.devconnect.DevConnect.service.AuthService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDTO register(RegisterRequestDTO registerRequest) {
        String normalizedEmail = registerRequest.getEmail().toLowerCase().trim();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException(normalizedEmail);
        }

        Developer developer = new Developer();
        developer.setName(registerRequest.getName());
        developer.setEmail(normalizedEmail);

        String passwordHash = passwordEncoder.encode(registerRequest.getPassword());

        User user = new User();
        user.setEmail(normalizedEmail);
        user.setPasswordHash(passwordHash);
        user.setRole(UserRole.DEVELOPER);
        user.setDeveloper(developer);

        User createdUser = userRepository.save(user);

        return AuthResponseDTO.of(
                createdUser.getId(),
                createdUser.getEmail(),
                createdUser.getRole().name(),
                "User registered successfully");
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDTO login(LoginRequestDTO loginRequest) {
        String normalizedEmail = loginRequest.getEmail().toLowerCase().trim();
        Optional<User> userOptional = userRepository.findByEmail(normalizedEmail);

        if (userOptional.isEmpty()) {
            throw new InvalidCredentialsException();
        }

        if (!passwordEncoder.matches(loginRequest.getPassword(),
                userOptional.get().getPasswordHash())) {
            throw new InvalidCredentialsException();
        }
        User user = userOptional.get();

        return AuthResponseDTO.of(user.getId(),
                user.getEmail(),
                user.getRole().name(),
                "Login successful");
    }

    // @Override
    // public AuthResponseDTO login(LoginRequestDTO loginRequest) {

    // String normalizedEmail = loginRequest.getEmail().toLowerCase().trim();
    // User user = userRepository.findByEmail(normalizedEmail)
    // .orElseThrow(() -> new InvalidCredentialsException());

    // if (!passwordEncoder.matches(loginRequest.getPassword(),
    // user.getPasswordHash())) {
    // throw new InvalidCredentialsException();
    // }

    // return AuthResponseDTO.of(
    // user.getId(),
    // user.getEmail(),
    // user.getRole().name(),
    // "User logged in successfully");
    // }
}