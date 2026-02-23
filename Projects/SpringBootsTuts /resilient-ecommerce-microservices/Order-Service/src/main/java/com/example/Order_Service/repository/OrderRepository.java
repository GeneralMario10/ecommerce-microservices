package com.example.Order_Service.repository;

import com.example.Order_Service.entity.OrderStuff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<OrderStuff, UUID> {
}
