package com.ecommerce.inventoryservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class OrderEventConsumer {

    @KafkaListener(topics = "order-created", groupId = "notification-service")
    public void consumeOrderEvent(String event) {
        System.out.println("Received order event: " + event);
    }
    
}
