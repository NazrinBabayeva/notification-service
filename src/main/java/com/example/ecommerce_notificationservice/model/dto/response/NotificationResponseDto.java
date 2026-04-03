package com.example.ecommerce_notificationservice.model.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@Builder
public class NotificationResponseDto {
    private Long notificationId;
    private Long orderId;
    private String channelEmail;
    private String targetEmail;
    private Boolean status;
    private LocalDateTime createdAt;
}
