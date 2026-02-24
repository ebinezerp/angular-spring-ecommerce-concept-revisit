package com.example.api_spring.catalog.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ProductVariant {

    private final UUID id;
    private final UUID productId;
    private String sku;
    private String title;
    private BigDecimal price;
    private BigDecimal compareAtPrice;
    private CurrencyCode currency;
    private BigDecimal weightInKg;
    private VariantStatus status;
    private final Instant createdAt;
    private Instant updatedAt;
    private final List<VariantOption> options = new ArrayList<>();

    public ProductVariant(
            UUID id,
            UUID productId,
            String sku,
            String title,
            BigDecimal price,
            BigDecimal compareAtPrice,
            CurrencyCode currency,
            BigDecimal weightInKg,
            VariantStatus status,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.productId = Objects.requireNonNull(productId, "productId is required");
        this.sku = requireNonBlank(sku, "sku is required");
        this.title = requireNonBlank(title, "title is required");
        this.price = requirePositive(price, "price must be greater than zero");
        this.compareAtPrice = compareAtPrice;
        this.currency = Objects.requireNonNull(currency, "currency is required");
        this.weightInKg = weightInKg;
        this.status = Objects.requireNonNull(status, "status is required");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt is required");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt is required");
    }

    public static ProductVariant create(
            UUID productId,
            String sku,
            String title,
            BigDecimal price,
            CurrencyCode currency
    ) {
        Instant now = Instant.now();
        return new ProductVariant(
                UUID.randomUUID(),
                productId,
                sku,
                title,
                price,
                null,
                currency,
                null,
                VariantStatus.ACTIVE,
                now,
                now
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductId() {
        return productId;
    }

    public String getSku() {
        return sku;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getCompareAtPrice() {
        return compareAtPrice;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public BigDecimal getWeightInKg() {
        return weightInKg;
    }

    public VariantStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public List<VariantOption> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public void updatePrice(BigDecimal newPrice) {
        this.price = requirePositive(newPrice, "price must be greater than zero");
        touch();
    }

    public void updateCompareAtPrice(BigDecimal newCompareAtPrice) {
        this.compareAtPrice = newCompareAtPrice;
        touch();
    }

    public void updateWeight(BigDecimal newWeightInKg) {
        this.weightInKg = newWeightInKg;
        touch();
    }

    public void rename(String newTitle) {
        this.title = requireNonBlank(newTitle, "title is required");
        touch();
    }

    public void changeSku(String newSku) {
        this.sku = requireNonBlank(newSku, "sku is required");
        touch();
    }

    public void activate() {
        this.status = VariantStatus.ACTIVE;
        touch();
    }

    public void deactivate() {
        this.status = VariantStatus.INACTIVE;
        touch();
    }

    public void addOption(VariantOption option) {
        VariantOption candidate = Objects.requireNonNull(option, "option is required");
        boolean duplicateOptionName = this.options.stream()
                .map(VariantOption::getOptionName)
                .anyMatch(existingName -> existingName.equalsIgnoreCase(candidate.getOptionName()));
        if (duplicateOptionName) {
            throw new IllegalArgumentException("duplicate option name for variant: " + candidate.getOptionName());
        }
        this.options.add(candidate);
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    private static BigDecimal requirePositive(BigDecimal value, String message) {
        Objects.requireNonNull(value, message);
        if (value.signum() <= 0) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
