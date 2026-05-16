package com.example.orderapp.mapper;

import com.example.orderapp.dto.response.OrderItemResponse;
import com.example.orderapp.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = ProductMapper.class)
public interface OrderItemMapper {
    @Mapping(target = "product", source = "product")
    OrderItemResponse toOrderItemResponse(OrderItem orderItem);
}