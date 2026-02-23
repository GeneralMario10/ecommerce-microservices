package com.example.Order_Service.client;

import com.example.Order_Service.dtos.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.UUID;

@FeignClient(name = "Payment-Service",url = "http://localhost:8083")
public interface PaymentClient {
    @PostMapping("/api/payments")
    PaymentResponse createPayment(@RequestParam UUID id, @RequestParam BigDecimal amount);
}
