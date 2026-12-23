package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.auth.AuthResponseDTO;
import com.devconnect.DevConnect.dto.auth.LoginRequestDTO;
import com.devconnect.DevConnect.dto.auth.RegisterRequestDTO;
import com.devconnect.DevConnect.exception.EmailAlreadyExistsException;
import com.devconnect.DevConnect.repository.UserRepository;
import com.devconnect.DevConnect.service.AuthService;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override
    public AuthResponseDTO register(RegisterRequestDTO registerRequest) {
        String normalizedEmail = registerRequest.getEmail().toLowerCase().trim();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException(normalizedEmail);
        }

        return null;
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO loginRequest) {
        return null;
    }
}