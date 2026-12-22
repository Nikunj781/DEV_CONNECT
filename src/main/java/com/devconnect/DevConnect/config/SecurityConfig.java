package com.devconnect.DevConnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    /**
     * BCryptPasswordEncoder with cost factor 12.
     *
     * Cost 12 means 2^12 = 4,096 iterations.
     * Each hash takes approximately 400ms on typical server hardware.
     * This makes brute-force attacks extremely slow.
     *
     * This bean is application-scoped — create once, reuse everywhere.
     * Never instantiate BCryptPasswordEncoder inline in your service classes.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}