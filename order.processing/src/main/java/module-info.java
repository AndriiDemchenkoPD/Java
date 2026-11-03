module order.processing {
    requires order.model;
    requires order.storage;
    requires order.concurrency;
    requires java.base;
    requires javafaker;

    exports com.example.order.processing;
    exports com.example.order.processing.exception;
}