package com.example.orderapp.mapper;

import com.example.orderapp.dto.response.ProductResponse;
import com.example.orderapp.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    ProductResponse toProductResponse(Product product);
}