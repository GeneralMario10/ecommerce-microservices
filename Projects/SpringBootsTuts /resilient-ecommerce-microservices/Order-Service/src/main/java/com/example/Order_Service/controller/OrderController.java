package com.example.Order_Service.controller;

import com.example.Order_Service.dtos.CreateOrderRequest;
import com.example.Order_Service.dtos.OrderResponse;
import com.example.Order_Service.entity.OrderStuff;
import com.example.Order_Service.repository.OrderRepository;
import com.example.Order_Service.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository repo;
    @PostMapping
    public OrderStuff create(
            @Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }
    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable UUID id){
        OrderStuff orderStuff = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));
        System.out.println("id : "+orderStuff.getPaymentId());
        OrderResponse response = new OrderResponse();
        response.setProductId(orderStuff.getProductId());
        response.setQuantity(orderStuff.getQuantity());
        response.setTotalPrice(orderStuff.getTotalPrice());
        response.setPaymentId(orderStuff.getPaymentId());

        return response;
    }
    @GetMapping("/test")
    public String test() {
        log.info("INSIDE CONTROLLER");
        return "ok";

    }


}

