package com.example.ecommerce_notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ECommerceNotificationserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ECommerceNotificationserviceApplication.class, args);
    }

}
