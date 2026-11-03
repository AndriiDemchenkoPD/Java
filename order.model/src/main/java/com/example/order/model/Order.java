package com.example.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Builder
@ToString
@AllArgsConstructor
public class Order<T extends Product> {
    private final String orderId;
    private final T product;
    private final int quantity;
    private final LocalDateTime createdAt;
}