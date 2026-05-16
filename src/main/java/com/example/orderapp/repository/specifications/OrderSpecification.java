package com.example.orderapp.repository.specifications;

import com.example.orderapp.entity.Order;
import com.example.orderapp.entity.OrderStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderSpecification {

    public static Specification<Order> byUserId(UUID userId) {
        return (root, query, cb) -> userId == null ? null : cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Order> byStatus(OrderStatus status) {
        return (root, query, cb) -> status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Order> byOrderNumber(String orderNumber) {
        return (root, query, cb) -> orderNumber == null ? null : cb.like(root.get("orderNumber"), "%" + orderNumber + "%");
    }

    public static Specification<Order> byDateRange(LocalDateTime fromDate, LocalDateTime toDate) {
        return (root, query, cb) -> {
            if (fromDate == null && toDate == null) return null;
            List<Predicate> predicates = new ArrayList<>();
            if (fromDate != null) predicates.add(cb.greaterThanOrEqualTo(root.get("orderDate"), fromDate));
            if (toDate != null) predicates.add(cb.lessThanOrEqualTo(root.get("orderDate"), toDate));
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}