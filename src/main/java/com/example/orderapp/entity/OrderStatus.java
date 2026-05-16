package com.example.orderapp.entity;

import lombok.Getter;

@Getter
public enum OrderStatus {
    PENDING("Ожидает обработки"),
    CONFIRMED("Подтверждён"),
    PROCESSING("В обработке"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменён");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }
}