package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.exception.OrderProcessingException;
import com.example.order.storage.OrderRepository;
import java.util.Objects;
import java.util.Optional;

public final class OrderService {
    private final OrderRepository repository;
    private final OrderProcessor<Product> processor;

    public OrderService(OrderRepository repository, OrderProcessor<Product> processor) {
        this.repository = Objects.requireNonNull(repository, "repository");
        this.processor = Objects.requireNonNull(processor, "processor");
    }

    public void submit(Order<? extends Product> order) throws OrderProcessingException {
        processor.process(order);
        repository.save(order);
    }

    public Optional<Order<? extends Product>> find(String orderId) {
        return repository.findByOrderId(orderId);
    }
}
