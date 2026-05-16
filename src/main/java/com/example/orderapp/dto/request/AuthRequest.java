package com.example.orderapp.dto.request;

import lombok.Builder;

@Builder
public record AuthRequest(String username, String password) {}