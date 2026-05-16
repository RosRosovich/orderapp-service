package com.example.orderapp.service;

import com.example.orderapp.dto.request.PageRequest;
import com.example.orderapp.dto.response.ProductResponse;
import com.example.orderapp.entity.Product;
import com.example.orderapp.exception.NotFoundException;
import com.example.orderapp.mapper.ProductMapper;
import com.example.orderapp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public Page<ProductResponse> getAllProducts(PageRequest pageRequest) {
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(
                pageRequest.getPageable(), pageRequest.getSize()
        );
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(productMapper::toProductResponse);
    }

    public ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Товар не найден"));
        return productMapper.toProductResponse(product);
    }

    public Page<ProductResponse> getProductsByCategory(String category, PageRequest pageRequest) {
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(
                pageRequest.getPageable(), pageRequest.getSize()
        );
        Page<Product> products = productRepository.findByCategory(category, pageable);
        return products.map(productMapper::toProductResponse);
    }

    public Page<ProductResponse> searchProductsByName(String name, PageRequest pageRequest) {
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(
                pageRequest.getPageable(), pageRequest.getSize()
        );
        Page<Product> products = productRepository.findByNameContainingIgnoreCase(name, pageable);
        return products.map(productMapper::toProductResponse);
    }
}