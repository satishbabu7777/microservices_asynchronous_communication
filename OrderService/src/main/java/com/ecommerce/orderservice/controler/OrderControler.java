package com.ecommerce.orderservice.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.orderservice.event.OrderCreatedEvent;
import com.ecommerce.orderservice.service.OrderEventProducer;

@RestController
@RequestMapping("/orders")
public class OrderControler {
    
    @Autowired
    private OrderEventProducer orderEventProducer;

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderCreatedEvent event) {
        orderEventProducer.publish(event);
        return ResponseEntity.ok("Order created and event published");
    }
   
}
