package com.example.ecommerce_notificationservice.model.dto.request;

import lombok.Data;

@Data
public class NotificationRequestDto {
    private Long orderId;
    private String channelEmail;
    private String targetEmail;
}
