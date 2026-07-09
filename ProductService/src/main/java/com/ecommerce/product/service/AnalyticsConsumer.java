package com.ecommerce.product.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class AnalyticsConsumer {

    @KafkaListener(topics = "order-created", groupId = "analytics-service")
    public void consumeOrderEvent(String event) {   
        System.out.println("Received order event for analytics: " + event);
    }
    
}
