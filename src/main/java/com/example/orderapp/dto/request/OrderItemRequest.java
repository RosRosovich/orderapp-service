package com.example.orderapp.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record OrderItemRequest(
        @NotNull UUID productId,
        @NotNull Integer quantity
) {}