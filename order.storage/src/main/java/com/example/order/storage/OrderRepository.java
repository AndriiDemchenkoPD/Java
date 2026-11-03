package com.example.order.storage;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.storage.internal.InMemoryOrderRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    <T extends Product> void save(Order<T> order);
    <T extends Product> List<Order<T>> findAllByProductType(Class<T> productType);
    List<Order<? extends Product>> findAll();
    Optional<Order<? extends Product>> findByOrderId(String orderId);

    static OrderRepository createInMemory() {
        return new InMemoryOrderRepository();
    }
}
