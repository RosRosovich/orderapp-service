package com.example.orderapp.service;

import com.example.orderapp.dto.request.AuthRequest;
import com.example.orderapp.dto.response.AuthResponse;
import com.example.orderapp.security.CustomUserDetails;
import com.example.orderapp.security.CustomUserDetailsService;
import com.example.orderapp.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailService;
    private final JwtService jwtService;

    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        CustomUserDetails user = customUserDetailService.loadUserByUsername(request.username());
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder().token(jwtToken).build();
    }
}