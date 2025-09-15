package com.distributed.order.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
@Data
public class Inventory {
    @Id
    private Long productId;
    private Integer stockCount;
    private LocalDateTime updatedAt;
}