package com.example.orderapp.dto.response;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
public record OrderItemResponse(
        UUID id,
        ProductResponse product,
        Integer quantity,
        BigDecimal priceAtTime,
        BigDecimal subtotal
) {}