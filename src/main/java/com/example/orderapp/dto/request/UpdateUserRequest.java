package com.example.orderapp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

@Builder
public record UpdateUserRequest(
        String firstName,
        String lastName,
        @Email(message = "Неверный формат email") String email,
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Неверный формат телефона") String phone
) {}