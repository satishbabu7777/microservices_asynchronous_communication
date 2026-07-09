package com.ecommerce.orderservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ecommerce.orderservice.event.OrderCreatedEvent;


@Service
public class OrderEventProducer {

    private final String TOPIC  = "order-created";

    @Autowired
    private KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void publish(OrderCreatedEvent event) {
        kafkaTemplate.send(TOPIC , event.productId(),event);
    }
   
}
