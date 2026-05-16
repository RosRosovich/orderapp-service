package com.example.orderapp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record CreateOrderRequest(
        @NotBlank(message = "Адрес доставки обязателен") String shippingAddress,
        @NotBlank(message = "Способ оплаты обязателен") String paymentMethod,
        @NotEmpty(message = "Заказ не может быть пустым") List<OrderItemRequest> items
) {}