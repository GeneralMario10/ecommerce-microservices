package com.example.Payment_Service.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class PaymentResponse {

    private UUID id;
    private UUID orderId;
    private String status;
    private BigDecimal amount;

    // getters & setters
}

