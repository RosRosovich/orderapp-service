package com.example.orderapp.dto.response;

import lombok.Builder;

@Builder
public record AuthResponse(String token) {}