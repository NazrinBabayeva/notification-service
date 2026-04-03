package com.example.ecommerce_notificationservice.service;

import com.example.ecommerce_notificationservice.event.OrderCreatedEvent;
import com.example.ecommerce_notificationservice.model.entity.NotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Component
@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendOrderMail(NotificationEvent notification) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(notification.getTargetEmail());
        message.setSubject("Order Created: " + notification.getOrderId());
        message.setText(
                "Salam,\n\n" +
                        "Sizin sifarişiniz uğurla yaradıldı. Sifariş nömrəsi: " + notification.getOrderId() + "\n\n" +
                        "Sifarişinizlə bağlı növbəti mərhələlər:\n" +
                        "1. Sifarişinizin işlənməsi və təsdiqlənməsi.\n" +
                        "2. Göndərmə və çatdırılma detalları.\n" +
                        "3. Hər hansı yeniləmə və ya dəyişiklik barədə sizə məlumat veriləcək.\n\n" +
                        "Zəhmət olmasa, sifarişinizin statusunu izləmək üçün hesabınıza daxil olun.\n\n" +
                        "Diqqətinizə görə təşəkkür edirik və uğurlu alış-veriş arzulayırıq.\n\n" +
                        "Hörmətlə,\n" +
                        "Sizin Nezzshop komandası"
        );

        System.out.println("Sending email to: " + notification.getTargetEmail());
        mailSender.send(message);
        System.out.println("Email sent successfully!");
    }
}
