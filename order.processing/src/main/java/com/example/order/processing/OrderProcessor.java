package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.exception.OrderProcessingException;

import java.math.BigDecimal;

public class OrderProcessor<T extends Product> {

    public void process(Order<? extends T> order) throws OrderProcessingException {
        T product = order.getProduct();

        // Валідація узагальненого типу
        if (product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new OrderProcessingException(
                    "Invalid price: " + product.getPrice() + " for product " + product.getName(),
                    product.getClass()
            );
        }

        BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(order.getQuantity()));

        System.out.printf("[%s] Обробка замовлення #%s: %s (%s) x %d од. Разом: %s грн%n",
                Thread.currentThread().getName(),
                order.getOrderId(),
                product.getName(),
                product.getCategory(),
                order.getQuantity(),
                total);
    }

    // Статичний метод для демонстрації посилання на метод (Method Reference)
    public static <E extends Product> void logOrderDispatch(Order<E> order) {
        System.out.printf("[%s] [DISPATCH LOG] Замовлення #%s відправлено на доставку.%n",
                Thread.currentThread().getName(),
                order.getOrderId());
    }
}
