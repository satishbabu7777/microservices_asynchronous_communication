package com.ecommerce.inventoryservice.event;

public record OrderCreatedEvent(String orderId, String productId, double amount) {}
