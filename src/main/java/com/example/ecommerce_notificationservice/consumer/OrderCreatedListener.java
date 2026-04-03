package com.example.ecommerce_notificationservice.consumer;

import com.example.ecommerce_notificationservice.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderCreatedListener {

    @KafkaListener(
            topics = "order-created-topic",
            groupId = "notification-log-group"
    )
    public void consume(OrderCreatedEvent event) {

        log.info("Order created event received. Process succesfully! OrderId: {}", event.getOrderId());

    }
}
