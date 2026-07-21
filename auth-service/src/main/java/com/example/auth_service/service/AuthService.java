package com.example.auth_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_service.exception.BadCredentialsException;
import com.example.auth_service.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String login(String username, String password) {
        logger.info("Memproses login untuk username: {}", username);

        String hashedPassword = "$2a$10$2sRE1RRm.QmDbp.9jxVQxO4o4r1VmZpMoLL2HDvpTtpQYEnBpMve.";

        if ("admin".equals(username)
                && passwordEncoder.matches(password, hashedPassword)) {

            logger.info("Login berhasil, JWT dibuat untuk user: {}", username);

            return jwtUtil.generateToken(username);
        }

        logger.warn("Login gagal untuk username: {}", username);

        throw new BadCredentialsException("Username atau Password Salah");
    }

}