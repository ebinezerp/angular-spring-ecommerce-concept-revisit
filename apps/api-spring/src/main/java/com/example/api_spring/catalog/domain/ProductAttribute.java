package com.example.api_spring.catalog.domain;

import java.util.Objects;
import java.util.UUID;

public class ProductAttribute {

    private final UUID id;
    private final UUID productId;
    private String name;
    private String value;

    public ProductAttribute(UUID id, UUID productId, String name, String value) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.productId = Objects.requireNonNull(productId, "productId is required");
        this.name = requireNonBlank(name, "name is required");
        this.value = requireNonBlank(value, "value is required");
    }

    public static ProductAttribute create(UUID productId, String name, String value) {
        return new ProductAttribute(UUID.randomUUID(), productId, name, value);
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public void updateValue(String newValue) {
        this.value = requireNonBlank(newValue, "value is required");
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
