package com.example.ecommerce_notificationservice.mapper;

import com.example.ecommerce_notificationservice.event.OrderCreatedEvent;
import com.example.ecommerce_notificationservice.model.dto.request.NotificationRequestDto;
import com.example.ecommerce_notificationservice.model.dto.response.NotificationResponseDto;
import com.example.ecommerce_notificationservice.model.entity.NotificationEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface NotificationMapper {



    NotificationRequestDto entityToRequest(NotificationEvent entity);
    NotificationResponseDto entityToResponse(NotificationEvent entity);
    NotificationEvent requestToEntity(NotificationRequestDto requestDto);
    NotificationEvent responseToEntity(NotificationResponseDto responseDto);
    @Mapping(source = "email", target = "targetEmail")
    @Mapping(target = "notificationId", ignore = true)
    @Mapping(target = "channelEmail", constant = "EMAIL")
    @Mapping(target = "status", constant = "false")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    NotificationEvent toEntity(OrderCreatedEvent orderEvent);
    OrderCreatedEvent toOrderCreatedEvent(NotificationEvent notification);
}