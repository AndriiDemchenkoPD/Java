module order.storage {
    requires transitive order.model; // transitive дозволяє клієнтам модуля бачити типи моделі
    exports com.example.order.storage;
}