package com.example.ecommerce_notificationservice.repository;

import com.example.ecommerce_notificationservice.model.entity.NotificationEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<NotificationEvent, Long> {



}
