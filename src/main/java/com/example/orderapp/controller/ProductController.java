package com.example.orderapp.controller;

import com.example.orderapp.dto.request.PageRequest;
import com.example.orderapp.dto.response.ProductResponse;
import com.example.orderapp.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProducts(@Valid @ModelAttribute PageRequest pageRequest) {
        return ResponseEntity.ok(productService.getAllProducts(pageRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable UUID id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<Page<ProductResponse>> getProductsByCategory(
            @PathVariable String category,
            @Valid @ModelAttribute PageRequest pageRequest) {
        return ResponseEntity.ok(productService.getProductsByCategory(category, pageRequest));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponse>> searchProducts(
            @RequestParam String name,
            @Valid @ModelAttribute PageRequest pageRequest) {
        return ResponseEntity.ok(productService.searchProductsByName(name, pageRequest));
    }
}