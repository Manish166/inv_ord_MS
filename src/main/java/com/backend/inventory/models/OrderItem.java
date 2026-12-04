package com.backend.inventory.models;

import java.util.Objects;
import java.math.BigDecimal;

public record OrderItem(
    Product product,
    int quantity,
    BigDecimal unitPrice,
    BigDecimal dicountPerUnit,
    BigDecimal finalPrice
) {
    public OrderItem {
        Objects.requireNonNull(product, "Product cannot be null");
        Objects.requireNonNull(unitPrice, "Unit Price cannot be null");
        Objects.requireNonNull(unitPrice, "Discount cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Order quantity must be at least 1.");
        }
        if (unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit price cannot be zero");
        }
    }
    
    public BigDecimal subTotal() {
        return product.price().multiply(BigDecimal.valueOf(quantity));
    }
}