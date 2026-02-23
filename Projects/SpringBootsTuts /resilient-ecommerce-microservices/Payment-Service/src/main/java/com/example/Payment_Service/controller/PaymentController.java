package com.example.Payment_Service.controller;

import com.example.Payment_Service.dtos.CreatePaymentRequest;
import com.example.Payment_Service.dtos.PaymentResponse;
import com.example.Payment_Service.entity.Payment;
import com.example.Payment_Service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse create(
            @RequestParam UUID id, @RequestParam BigDecimal amount) {
        return paymentService.createPayment(id,amount);
    }

    @PutMapping("/{id}/success")
    public Payment success(@PathVariable UUID id) {
        return paymentService.markSuccess(id);
    }

    @PutMapping("/{id}/fail")
    public Payment fail(@PathVariable UUID id) {
        return paymentService.markFailed(id);
    }
}

