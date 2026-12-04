package com.backend.inventory.models;

import java.time.Instant;
import java.util.Objects;
import java.math.BigDecimal;

public record OrderItem(
    Product product,
    int quantity,
    BigDecimal discountPerUnit
) {
    public OrderItem {
        Objects.requireNonNull(product, "Product cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Order quantity must be at least 1.");
        }
    }
    
    public static OrderItem addToOrder(Product product, int quantity, Promotion promotion) {
        BigDecimal unitPrice = product.price();
        BigDecimal discount = BigDecimal.ZERO;

        if (promotion != null && promotion.isApplicableTo(product, Instant.now())) {
            discount = promotion.calculateDiscount(unitPrice);
        }

        return new OrderItem(product, quantity, discount);
        
    }
    public BigDecimal finalPriceofEachItem() {
        return product.price().subtract(discountPerUnit());
    }
    public BigDecimal subTotal() {
        return product.price().multiply(BigDecimal.valueOf(quantity));
    }
    public BigDecimal discountOnAll() {
        return discountPerUnit.multiply(BigDecimal.valueOf(quantity));
    }
    public BigDecimal subTotalAfterDiscount() {
        return subTotal().subtract(discountOnAll());
    }
    
}