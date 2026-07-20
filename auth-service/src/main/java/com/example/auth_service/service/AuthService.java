package com.example.auth_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_service.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String login(String username, String password) {

         String hashedPassword = "$2a$10$2sRE1RRm.QmDbp.9jxVQxO4o4r1VmZpMoLL2HDvpTtpQYEnBpMve.";

    if ("admin".equals(username)
            && passwordEncoder.matches(password, hashedPassword)) {

        return jwtUtil.generateToken(username);
    }

    return null;
}

}