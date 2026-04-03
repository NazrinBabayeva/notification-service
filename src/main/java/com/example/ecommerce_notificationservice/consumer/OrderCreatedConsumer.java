package com.example.ecommerce_notificationservice.consumer;

import com.example.ecommerce_notificationservice.event.OrderCreatedEvent;
import com.example.ecommerce_notificationservice.service.EmailService;
import com.example.ecommerce_notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "order-created-topic",
                   groupId = "notification-group")
    public void listen(OrderCreatedEvent orderEvent) {

        notificationService.createNotification(orderEvent);

    }
}


