package com.example.ecommerce_notificationservice.event;

import lombok.*;

import java.math.BigDecimal;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderCreatedEvent {
    private Long orderId;
    private Long productId;
    private int quantity;
    private BigDecimal price;
    private String email;


}
