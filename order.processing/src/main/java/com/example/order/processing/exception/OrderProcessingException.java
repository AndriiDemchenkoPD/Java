package com.example.order.processing.exception;

public class OrderProcessingException extends Exception {
    private final Class<?> productType;

    public OrderProcessingException(String message, Class<?> productType) {
        super(message);
        this.productType = productType;
    }

    public Class<?> getProductType() {
        return productType;
    }
}