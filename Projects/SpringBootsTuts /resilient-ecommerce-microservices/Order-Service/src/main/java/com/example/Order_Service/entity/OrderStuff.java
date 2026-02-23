package com.example.Order_Service.entity;

import com.example.Order_Service.entity.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderStuff {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private UUID productId;

//    @Column(nullable = false)
//    private UUID vendorId;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false,length = 30)
    private OrderStatus status;
    @Column(nullable = false)
    private UUID paymentId;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
