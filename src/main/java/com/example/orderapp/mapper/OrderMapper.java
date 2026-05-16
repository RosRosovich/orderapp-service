package com.example.orderapp.mapper;

import com.example.orderapp.dto.response.OrderResponse;
import com.example.orderapp.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserMapper.class, OrderItemMapper.class})
public interface OrderMapper {
    @Mapping(target = "user", source = "user")
    @Mapping(target = "items", source = "items")
    OrderResponse toOrderResponse(Order order);
}