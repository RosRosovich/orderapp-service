package com.example.orderapp.service;

import com.example.orderapp.dto.request.CreateOrderRequest;
import com.example.orderapp.dto.request.OrderFilterRequest;
import com.example.orderapp.dto.request.OrderItemRequest;
import com.example.orderapp.dto.response.OrderPageResponse;
import com.example.orderapp.dto.response.OrderResponse;
import com.example.orderapp.entity.Order;
import com.example.orderapp.entity.OrderItem;
import com.example.orderapp.entity.OrderStatus;
import com.example.orderapp.entity.Product;
import com.example.orderapp.entity.User;
import com.example.orderapp.exception.BadRequestException;
import com.example.orderapp.exception.NotFoundException;
import com.example.orderapp.mapper.OrderMapper;
import com.example.orderapp.repository.OrderRepository;
import com.example.orderapp.repository.ProductRepository;
import com.example.orderapp.repository.UserRepository;
import com.example.orderapp.repository.specifications.OrderSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse createOrder(UUID userId, CreateOrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден"));

        Order order = Order.builder()
                .user(user)
                .status(OrderStatus.PENDING)
                .shippingAddress(request.shippingAddress())
                .paymentMethod(request.paymentMethod())
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.items()) {
            Product product = productRepository.findById(itemRequest.productId())
                    .orElseThrow(() -> new NotFoundException("Товар не найден: " + itemRequest.productId()));

            if (product.getStockQuantity() < itemRequest.quantity()) {
                throw new BadRequestException("Недостаточно товара на складе: " + product.getName());
            }

            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity()));
            totalAmount = totalAmount.add(subtotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.quantity())
                    .priceAtTime(product.getPrice())
                    .subtotal(subtotal)
                    .build();

            orderItems.add(orderItem);

            product.setStockQuantity(product.getStockQuantity() - itemRequest.quantity());
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);
        order.setItems(new java.util.HashSet<>(orderItems));

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toOrderResponse(savedOrder);
    }

    public OrderPageResponse getUserOrders(UUID userId, OrderFilterRequest request) {
        Specification<Order> spec = Specification.where(OrderSpecification.byUserId(userId))
                .and(OrderSpecification.byStatus(request.getStatus()))
                .and(OrderSpecification.byOrderNumber(request.getOrderNumber()))
                .and(OrderSpecification.byDateRange(request.getFromDate(), request.getToDate()));

        Page<Order> orders = orderRepository.findAll(spec,
                PageRequest.of(request.getPageable(), request.getSize()));

        List<OrderResponse> orderResponses = orders.getContent().stream()
                .map(orderMapper::toOrderResponse)
                .toList();

        return OrderPageResponse.builder()
                .content(orderResponses)
                .page(orders.getNumber() + 1)
                .totalPages(orders.getTotalPages())
                .totalElements(orders.getTotalElements())
                .build();
    }

    public OrderResponse getOrderById(UUID orderId, UUID userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Заказ не найден"));

        if (!order.getUser().getId().equals(userId)) {
            throw new BadRequestException("У вас нет доступа к этому заказу");
        }

        return orderMapper.toOrderResponse(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(UUID orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Заказ не найден"));

        order.setStatus(status);
        if (status == OrderStatus.DELIVERED) {
            order.setDeliveryDate(LocalDateTime.now());
        }

        Order updatedOrder = orderRepository.save(order);
        return orderMapper.toOrderResponse(updatedOrder);
    }

    @Transactional
    public void cancelOrder(UUID orderId, UUID userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Заказ не найден"));

        if (!order.getUser().getId().equals(userId)) {
            throw new BadRequestException("У вас нет доступа к этому заказу");
        }

        if (order.getStatus() != OrderStatus.PENDING && order.getStatus() != OrderStatus.CONFIRMED) {
            throw new BadRequestException("Нельзя отменить заказ в статусе: " + order.getStatus().getDescription());
        }

        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    public OrderPageResponse getAllOrders(OrderFilterRequest request) {
        Specification<Order> spec = Specification.where(OrderSpecification.byStatus(request.getStatus()))
                .and(OrderSpecification.byOrderNumber(request.getOrderNumber()))
                .and(OrderSpecification.byDateRange(request.getFromDate(), request.getToDate()));

        Page<Order> orders = orderRepository.findAll(spec,
                PageRequest.of(request.getPageable(), request.getSize()));

        List<OrderResponse> orderResponses = orders.getContent().stream()
                .map(orderMapper::toOrderResponse)
                .toList();

        return OrderPageResponse.builder()
                .content(orderResponses)
                .page(orders.getNumber() + 1)
                .totalPages(orders.getTotalPages())
                .totalElements(orders.getTotalElements())
                .build();
    }
}