package com.example.api_spring.catalog.domain;

import java.util.Objects;
import java.util.UUID;

public class ProductImage {

    private final UUID id;
    private final UUID productId;
    private UUID productVariantId;
    private String url;
    private String altText;
    private int sortOrder;
    private boolean primary;

    public ProductImage(
            UUID id,
            UUID productId,
            UUID productVariantId,
            String url,
            String altText,
            int sortOrder,
            boolean primary
    ) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.productId = Objects.requireNonNull(productId, "productId is required");
        this.productVariantId = productVariantId;
        this.url = requireNonBlank(url, "url is required");
        this.altText = altText;
        this.sortOrder = sortOrder;
        this.primary = primary;
    }

    public static ProductImage createForProduct(UUID productId, String url, String altText, int sortOrder, boolean primary) {
        return new ProductImage(UUID.randomUUID(), productId, null, url, altText, sortOrder, primary);
    }

    public static ProductImage createForVariant(
            UUID productId,
            UUID productVariantId,
            String url,
            String altText,
            int sortOrder,
            boolean primary
    ) {
        return new ProductImage(UUID.randomUUID(), productId, productVariantId, url, altText, sortOrder, primary);
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductId() {
        return productId;
    }

    public UUID getProductVariantId() {
        return productVariantId;
    }

    public String getUrl() {
        return url;
    }

    public String getAltText() {
        return altText;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public boolean isPrimary() {
        return primary;
    }

    public void markAsPrimary() {
        this.primary = true;
    }

    public void markAsSecondary() {
        this.primary = false;
    }

    public void updateUrl(String newUrl) {
        this.url = requireNonBlank(newUrl, "url is required");
    }

    public void updateAltText(String newAltText) {
        this.altText = newAltText;
    }

    public void updateSortOrder(int newSortOrder) {
        this.sortOrder = newSortOrder;
    }

    public void attachToVariant(UUID newProductVariantId) {
        this.productVariantId = Objects.requireNonNull(newProductVariantId, "productVariantId is required");
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
