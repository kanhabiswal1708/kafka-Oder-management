package com.ordermanagement.notification.listener;

import com.ordermanagement.notification.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private static final Logger log = LoggerFactory.getLogger(OrderEventListener.class);

    @KafkaListener(topics = "order-events", groupId = "notification-service-group")
    public void handleOrderEvent(OrderEvent event) {
        log.info("===========================================");
        log.info("📧 NOTIFICATION SERVICE - Order Event Received");
        log.info("Order ID: {}", event.getOrderId());
        log.info("Product ID: {}", event.getProductId());
        log.info("Quantity: {}", event.getQuantity());
        log.info("Total Price: ${}", event.getTotalPrice());
        log.info("Status: {}", event.getStatus());
        log.info("Sending notification...");
        log.info("✅ Notification sent successfully");
        log.info("===========================================");
    }
}
