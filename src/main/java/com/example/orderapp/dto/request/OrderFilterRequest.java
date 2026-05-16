package com.example.orderapp.dto.request;

import com.example.orderapp.entity.OrderStatus;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class OrderFilterRequest extends PageRequest {
    private OrderStatus status;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private String orderNumber;
}