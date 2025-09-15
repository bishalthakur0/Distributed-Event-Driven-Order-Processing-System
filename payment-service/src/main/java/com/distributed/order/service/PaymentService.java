package com.distributed.order.service;

import com.distributed.order.entity.Order;
import com.distributed.order.entity.OrderStatus;
import com.distributed.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @KafkaListener(topics = "order-events", groupId = "payment-group")
    public void handleOrderEvent(String message) {
        // Assuming message format is "OrderPlaced:ORDER_ID"
        if (message.startsWith("OrderPlaced:")) {
            Long orderId = Long.parseLong(message.substring("OrderPlaced:".length()));
            System.out.println("Payment Service: Received Order Placed event for Order ID: " + orderId);

            // Simulate payment processing
            // In a real scenario, this would involve calling a payment gateway
            boolean paymentSuccessful = Math.random() > 0.1; // 90% success rate

            orderRepository.findById(orderId).ifPresent(order -> {
                if (paymentSuccessful) {
                    order.setStatus(OrderStatus.PAID);
                    System.out.println("Payment successful for Order ID: " + orderId + ". Status updated to PAID.");
                } else {
                    order.setStatus(OrderStatus.CANCELLED);
                    System.out.println("Payment failed for Order ID: " + orderId + ". Status updated to CANCELLED.");
                }
                order.setUpdatedAt(LocalDateTime.now());
                orderRepository.save(order);
            });
        }
    }
}