package com.example.order.processing;

import com.example.order.concurrency.ThreadManager;
import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.exception.OrderProcessingException;
import com.example.order.storage.OrderRepository;
import com.github.javafaker.Faker;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class Main {
    private static final Faker faker = new Faker();

    public static void main(String[] args) {
        OrderRepository repository = OrderRepository.createInMemory();
        OrderProcessor<Product> processor = new OrderProcessor<>();

        System.out.println("=== 1. Генерація даних замовлень через Faker та Builder ===");
        List<Order<? extends Product>> initialOrders = generateMockOrders(8);

        // Збереження через посилання на метод
        initialOrders.forEach(repository::save);

        System.out.println("\n=== 2. Фільтрація за типом (Лямбда-вирази) ===");
        // Використання generics та фільтрації через Predicate
        List<Order<Electronics>> electronicsOrders = repository.findAllByProductType(Electronics.class);
        System.out.println("Знайдено замовлень електроніки: " + electronicsOrders.size());

        List<Order<Clothing>> clothingOrders = repository.findAllByProductType(Clothing.class);
        System.out.println("Знайдено замовлень одягу: " + clothingOrders.size());

        System.out.println("\n=== 3. Багатопотокова обробка замовлень ===");
        try (ThreadManager threadManager = new ThreadManager(4)) {
            List<CompletableFuture<Void>> futures = new ArrayList<>();

            for (Order<? extends Product> order : repository.findAll()) {
                // Лямбда-вираз для створення асинхронної задачі
                CompletableFuture<Void> future = threadManager.executeTask(() -> {
                    try {
                        // Обробка замовлення з типізованим виключенням
                        processOrderGeneric(processor, order);
                    } catch (OrderProcessingException e) {
                        System.err.printf("[%s] Помилка обробки типу %s: %s%n",
                                Thread.currentThread().getName(),
                                e.getProductType().getSimpleName(),
                                e.getMessage());
                    }
                });
                futures.add(future);
            }

            // Очікування завершення всіх потоків
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

            System.out.println("\n=== 4. Сповіщення про доставку (Method Reference) ===");
            // Використання OrderProcessor::logOrderDispatch
            repository.findAll().forEach(OrderProcessor::logOrderDispatch);
        }
    }

    // Допоміжний метод із захопленням generic wildcards
    private static <T extends Product> void processOrderGeneric(OrderProcessor<Product> processor, Order<T> order)
            throws OrderProcessingException {
        @SuppressWarnings("unchecked")
        Order<Product> casted = (Order<Product>) order;
        processor.process(casted);
    }

    // Генерація мокових даних через Builder (Lombok) та Faker
    private static List<Order<? extends Product>> generateMockOrders(int count) {
        List<Order<? extends Product>> orders = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            if (i % 2 == 0) {
                Electronics electronics = Electronics.builder()
                        .id(UUID.randomUUID().toString())
                        .name(faker.commerce().productName())
                        .price(BigDecimal.valueOf(faker.number().randomDouble(2, 500, 25000)))
                        .warrantyMonths(faker.number().numberBetween(12, 36))
                        .voltage("220V")
                        .build();

                orders.add(Order.<Electronics>builder()
                        .orderId(UUID.randomUUID().toString().substring(0, 8))
                        .product(electronics)
                        .quantity(faker.number().numberBetween(1, 3))
                        .createdAt(LocalDateTime.now())
                        .build());
            } else {
                Clothing clothing = Clothing.builder()
                        .id(UUID.randomUUID().toString())
                        .name(faker.commerce().productName())
                        .price(BigDecimal.valueOf(faker.number().randomDouble(2, 100, 3000)))
                        .size(faker.options().option("S", "M", "L", "XL"))
                        .material(faker.commerce().material())
                        .build();

                orders.add(Order.<Clothing>builder()
                        .orderId(UUID.randomUUID().toString().substring(0, 8))
                        .product(clothing)
                        .quantity(faker.number().numberBetween(1, 5))
                        .createdAt(LocalDateTime.now())
                        .build());
            }
        }
        return orders;
    }
}