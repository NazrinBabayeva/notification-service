package com.example.ecommerce_notificationservice.service;

import com.example.ecommerce_notificationservice.event.OrderCreatedEvent;
import com.example.ecommerce_notificationservice.mapper.NotificationMapper;
import com.example.ecommerce_notificationservice.model.dto.request.NotificationRequestDto;
import com.example.ecommerce_notificationservice.model.dto.response.NotificationResponseDto;
import com.example.ecommerce_notificationservice.model.entity.NotificationEvent;
import com.example.ecommerce_notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;
    private final NotificationMapper mapper;
    private final EmailService emailService;

    public void createNotification(OrderCreatedEvent orderEvent) {
        NotificationEvent notification = mapper.toEntity(orderEvent);

        repository.save(notification);

        emailService.sendOrderMail(notification);
    }
    // CREATE
    public NotificationResponseDto createNotification(NotificationRequestDto requestDTO) {
        NotificationEvent entity = mapper.requestToEntity(requestDTO);
        NotificationEvent saved = repository.save(entity);
        return mapper.entityToResponse(saved);
    }

    // READ ALL
    public List<NotificationResponseDto> getAllNotifications() {
        return repository.findAll()
                .stream()
                .map(mapper::entityToResponse)
                .collect(Collectors.toList());
    }

    // READ BY ID
    public NotificationResponseDto getNotificationById(Long id) {
        NotificationEvent entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        return mapper.entityToResponse(entity);
    }

    // UPDATE
    public NotificationResponseDto updateNotification(Long id, NotificationRequestDto requestDTO) {
        NotificationEvent entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        NotificationEvent updatedEntity = mapper.requestToEntity(requestDTO);
        updatedEntity.setNotificationId(entity.getNotificationId()); // id-ni qoruyuruq
        NotificationEvent saved = repository.save(updatedEntity);
        return mapper.entityToResponse(saved);
    }

    // DELETE
    public void deleteNotification(Long id) {
        repository.deleteById(id);
    }

}
