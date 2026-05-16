package com.example.orderapp.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class OrderPageResponse {
    private List<OrderResponse> content;
    private Integer page;
    private Integer totalPages;
    private Long totalElements;
}