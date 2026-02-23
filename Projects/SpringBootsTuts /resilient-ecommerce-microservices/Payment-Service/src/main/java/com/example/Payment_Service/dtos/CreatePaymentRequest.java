package com.example.Payment_Service.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class CreatePaymentRequest {
    @NotNull
    private UUID orderId;

    @NotNull
    @Positive
    private BigDecimal amount;

//    @NotBlank
//    private String paymentMethod;
}
