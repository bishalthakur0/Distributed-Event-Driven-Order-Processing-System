package com.distributed.order.service;

import com.distributed.order.entity.Inventory;
import com.distributed.order.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void handleOrderEvent(String message) {
        // Assuming message format is "OrderPlaced:ORDER_ID"
        if (message.startsWith("OrderPlaced:")) {
            Long orderId = Long.parseLong(message.substring("OrderPlaced:".length()));
            System.out.println("Inventory Service: Received Order Placed event for Order ID: " + orderId);
            // In a real scenario, you would fetch order details and update inventory
            // For simplicity, let's assume we decrement stock for a product with ID 1
            Long productId = 1L; // Example product ID
            Optional<Inventory> inventoryOptional = inventoryRepository.findById(productId);
            if (inventoryOptional.isPresent()) {
                Inventory inventory = inventoryOptional.get();
                if (inventory.getStockCount() > 0) {
                    inventory.setStockCount(inventory.getStockCount() - 1);
                    inventory.setUpdatedAt(LocalDateTime.now());
                    inventoryRepository.save(inventory);
                    System.out.println("Inventory updated for Product ID: " + productId + ", New stock: " + inventory.getStockCount());
                } else {
                    System.out.println("Product ID: " + productId + " is out of stock.");
                }
            } else {
                System.out.println("Inventory not found for Product ID: " + productId);
            }
        }
    }

    public Optional<Inventory> getInventoryByProductId(Long productId) {
        return inventoryRepository.findById(productId);
    }
}