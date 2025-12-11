package com.ordermanagement.order.service;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ordermanagement.order.client.ProductServiceClient;
import com.ordermanagement.order.dto.OrderEvent;
import com.ordermanagement.order.model.Order;
import com.ordermanagement.order.repository.OrderRepository;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    private static final String ORDER_EVENTS_TOPIC = "order-events";

    public OrderService(OrderRepository orderRepository,
                        ProductServiceClient productServiceClient,
                        KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order placeOrder(String productId, int quantity) {
        log.info("Placing order for productId: {}, quantity: {}", productId, quantity);

        // Check stock
        if (!productServiceClient.checkProductAvailability(productId, quantity)) {
            log.error("Insufficient stock for product: {}", productId);
            throw new IllegalArgumentException("Insufficient stock for product: " + productId);
        }

        // Get price
        double price = productServiceClient.getProductPrice(productId);
        double totalPrice = price * quantity;
        log.info("Price for product {}: {}, total: {}", productId, price, totalPrice);

        // Create order
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, String.valueOf(productId), quantity, totalPrice, "PENDING");

        // Save order
        Order savedOrder = orderRepository.save(order);
        log.info("Order saved: {}", orderId);

        // Publish event to Kafka (non-blocking)
        try {
            OrderEvent event = new OrderEvent(orderId, String.valueOf(productId), quantity, totalPrice, "CREATED");
            kafkaTemplate.send(ORDER_EVENTS_TOPIC, orderId, event);
            log.info("Kafka event sent for order: {}", orderId);
        } catch (Exception e) {
            log.warn("Failed to send Kafka event (continuing anyway): {}", e.getMessage());
        }

        // Update status
        order.setStatus("COMPLETED");
        orderRepository.update(order);
        log.info("Order completed: {}", orderId);

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
