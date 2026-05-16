package com.example.orderapp.dto.request;

import com.example.orderapp.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UpdateOrderStatusRequest(
        @NotNull OrderStatus status
) {}