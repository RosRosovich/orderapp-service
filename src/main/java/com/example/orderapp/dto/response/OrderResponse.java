package com.example.orderapp.dto.response;

import com.example.orderapp.entity.OrderStatus;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
public record OrderResponse(
        UUID id,
        String orderNumber,
        OrderStatus status,
        BigDecimal totalAmount,
        LocalDateTime orderDate,
        LocalDateTime deliveryDate,
        String shippingAddress,
        String paymentMethod,
        UserResponse user,
        List<OrderItemResponse> items
) {}