package com.example.order.storage.internal;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.storage.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class InMemoryOrderRepository implements OrderRepository {
    private final List<Order<? extends Product>> storage = new CopyOnWriteArrayList<>();

    @Override
    public <T extends Product> void save(Order<T> order) {
        storage.add(order);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Product> List<Order<T>> findAllByProductType(Class<T> productType) {
        return storage.stream()
                .filter(order -> productType.isInstance(order.getProduct()))
                .map(order -> (Order<T>) order)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order<? extends Product>> findAll() {
        return new ArrayList<>(storage);
    }

    @Override
    public Optional<Order<? extends Product>> findByOrderId(String orderId) {
        return storage.stream()
                .filter(order -> order.getOrderId().equals(orderId))
                .findFirst();
    }
}
