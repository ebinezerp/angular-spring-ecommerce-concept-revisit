package com.example.api_spring.catalog.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Product {
    private final UUID id;
    private String name;
    private String slug;
    private String shortDescription;
    private String description;
    private String brand;
    private UUID categoryId;
    private ProductStatus status;
    private boolean featured;
    private final Instant createdAt;
    private Instant updatedAt;
    private final List<ProductVariant> variants = new ArrayList<>();
    private final List<ProductImage> images = new ArrayList<>();
    private final List<ProductAttribute> attributes = new ArrayList<>();

    public Product(
            UUID id,
            String name,
            String slug,
            String shortDescription,
            String description,
            String brand,
            UUID categoryId,
            ProductStatus status,
            boolean featured,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.name = requireNonBlank(name, "name is required");
        this.slug = requireNonBlank(slug, "slug is required");
        this.shortDescription = shortDescription;
        this.description = description;
        this.brand = brand;
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId is required");
        this.status = Objects.requireNonNull(status, "status is required");
        this.featured = featured;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt is required");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt is required");
    }

    public static Product createDraft(
            String name,
            String slug,
            String shortDescription,
            String description,
            String brand,
            UUID categoryId
    ) {
        Instant now = Instant.now();
        return new Product(
                UUID.randomUUID(),
                name,
                slug,
                shortDescription,
                description,
                brand,
                categoryId,
                ProductStatus.DRAFT,
                false,
                now,
                now
        );
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public String getBrand() {
        return brand;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public boolean isFeatured() {
        return featured;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public List<ProductVariant> getVariants() {
        return Collections.unmodifiableList(variants);
    }

    public List<ProductImage> getImages() {
        return Collections.unmodifiableList(images);
    }

    public List<ProductAttribute> getAttributes() {
        return Collections.unmodifiableList(attributes);
    }

    public void rename(String newName) {
        this.name = requireNonBlank(newName, "name is required");
        touch();
    }

    public void changeSlug(String newSlug) {
        this.slug = requireNonBlank(newSlug, "slug is required");
        touch();
    }

    public void changeCategory(UUID newCategoryId) {
        this.categoryId = Objects.requireNonNull(newCategoryId, "categoryId is required");
        touch();
    }

    public void updateDescription(String newShortDescription, String newDescription) {
        this.shortDescription = newShortDescription;
        this.description = newDescription;
        touch();
    }

    public void updateBrand(String newBrand) {
        this.brand = newBrand;
        touch();
    }

    public void feature() {
        this.featured = true;
        touch();
    }

    public void unfeature() {
        this.featured = false;
        touch();
    }

    public void publish() {
        this.status = ProductStatus.ACTIVE;
        touch();
    }

    public void archive() {
        this.status = ProductStatus.ARCHIVED;
        touch();
    }

    public void addVariant(ProductVariant variant) {
        ProductVariant candidate = Objects.requireNonNull(variant, "variant is required");
        boolean duplicateSku = this.variants.stream()
                .map(ProductVariant::getSku)
                .anyMatch(existingSku -> existingSku.equalsIgnoreCase(candidate.getSku()));
        if (duplicateSku) {
            throw new IllegalArgumentException("duplicate sku for product: " + candidate.getSku());
        }
        this.variants.add(candidate);
        touch();
    }

    public void addImage(ProductImage image) {
        this.images.add(Objects.requireNonNull(image, "image is required"));
        touch();
    }

    public void addAttribute(ProductAttribute attribute) {
        this.attributes.add(Objects.requireNonNull(attribute, "attribute is required"));
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
