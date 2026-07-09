package com.ecommerce.product.event;

public record OrderCreatedEvent(String orderId, String productId, double amount) {}
