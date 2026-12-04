package com.backend.inventory.models;

import java.util.List;

public record Order(
    String id,
    List<OrderItem> items
) {
    public Order {
        
    }
    
}