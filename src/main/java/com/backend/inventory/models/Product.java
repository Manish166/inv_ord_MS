package com.backend.inventory.models;

import java.util.Objects;
import java.math.BigDecimal;

public record Product(
    String id,
    String sku,
    String name,
    String category,
    BigDecimal price,
    int quantity
) {
    public Product {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be null or blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank.");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Product category cannot be null or blank.");
        }
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product sku cannot be null or blank.");
        }
        Objects.requireNonNull(price, "Product price cannot be null.");
        if (price.compareTo(BigDecimal.ZERO) < 0){
            throw  new IllegalArgumentException("Product price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative.");
        }
    }
    public boolean isInStock() {
        return quantity > 0;
    }
    
    public boolean hasEnoughStock(int reqQuantity) {
        if (reqQuantity <= 0) {
            throw new IllegalArgumentException("Requested quantity must be positive.");
        }
        return quantity >= reqQuantity;
    }
    public Product deductStock(int soldQuantity) {
        if (!hasEnoughStock(soldQuantity)) {
            throw new IllegalStateException("Insufficient stock for SKU: " + sku);
        }
        return withQuantity(quantity - soldQuantity);
    }
    public Product reStock(int addedQuantity) {
        if (addedQuantity <= 0) {
            throw new IllegalArgumentException("Restock quantity must be more than 0");
        }
        return withQuantity(quantity + addedQuantity);
    }
    
    public Product updatePrice(BigDecimal newPrice) {
        Objects.requireNonNull(price, "Product new price cannot be null.");
        if (newPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Product new price must be more than 0");
        }
        return withPrice(newPrice);
    }
    private Product withQuantity(int newQuantity) {
        return new Product(id, sku, name, category, price, newQuantity);
    }
    private Product withPrice(BigDecimal newPrice) {
        return new Product(id, sku, name, category, newPrice, quantity);
    }
}