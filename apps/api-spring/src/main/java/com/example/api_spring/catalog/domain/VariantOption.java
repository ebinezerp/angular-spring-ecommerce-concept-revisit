package com.example.api_spring.catalog.domain;

import java.util.Objects;
import java.util.UUID;

public class VariantOption {

    private final UUID id;
    private final UUID productVariantId;
    private String optionName;
    private String optionValue;

    public VariantOption(UUID id, UUID productVariantId, String optionName, String optionValue) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.productVariantId = Objects.requireNonNull(productVariantId, "productVariantId is required");
        this.optionName = requireNonBlank(optionName, "optionName is required");
        this.optionValue = requireNonBlank(optionValue, "optionValue is required");
    }

    public static VariantOption create(UUID productVariantId, String optionName, String optionValue) {
        return new VariantOption(UUID.randomUUID(), productVariantId, optionName, optionValue);
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductVariantId() {
        return productVariantId;
    }

    public String getOptionName() {
        return optionName;
    }

    public String getOptionValue() {
        return optionValue;
    }

    public void updateValue(String newOptionValue) {
        this.optionValue = requireNonBlank(newOptionValue, "optionValue is required");
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
