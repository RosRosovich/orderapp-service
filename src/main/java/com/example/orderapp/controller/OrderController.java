package com.example.orderapp.controller;

import com.example.orderapp.dto.request.CreateOrderRequest;
import com.example.orderapp.dto.request.OrderFilterRequest;
import com.example.orderapp.dto.request.UpdateOrderStatusRequest;
import com.example.orderapp.dto.response.OrderPageResponse;
import com.example.orderapp.dto.response.OrderResponse;
import com.example.orderapp.dto.response.SuccessResponse;
import com.example.orderapp.security.CustomUserDetails;
import com.example.orderapp.service.OrderService;
import com.example.orderapp.util.CurrentUserProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        CustomUserDetails user = CurrentUserProvider.getCurrentUser();
        return ResponseEntity.ok(orderService.createOrder(user.getUserId(), request));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<OrderPageResponse> getUserOrders(@Valid @ModelAttribute OrderFilterRequest request) {
        CustomUserDetails user = CurrentUserProvider.getCurrentUser();
        return ResponseEntity.ok(orderService.getUserOrders(user.getUserId(), request));
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable UUID orderId) {
        CustomUserDetails user = CurrentUserProvider.getCurrentUser();
        return ResponseEntity.ok(orderService.getOrderById(orderId, user.getUserId()));
    }

    @PatchMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable UUID orderId,
            @Valid @RequestBody UpdateOrderStatusRequest request) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, request.status()));
    }

    @PostMapping("/{orderId}/cancel")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<SuccessResponse> cancelOrder(@PathVariable UUID orderId) {
        CustomUserDetails user = CurrentUserProvider.getCurrentUser();
        orderService.cancelOrder(orderId, user.getUserId());
        return ResponseEntity.ok(new SuccessResponse("Заказ успешно отменён"));
    }

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<OrderPageResponse> getAllOrders(@Valid @ModelAttribute OrderFilterRequest request) {
        return ResponseEntity.ok(orderService.getAllOrders(request));
    }
}