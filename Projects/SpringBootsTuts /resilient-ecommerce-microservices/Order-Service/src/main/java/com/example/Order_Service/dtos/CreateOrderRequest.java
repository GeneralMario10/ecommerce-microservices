package com.example.Order_Service.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;
@Setter
@Getter
public class CreateOrderRequest {

    @NotNull
    private UUID productId;

//    @NotNull
//    private UUID vendorId;

    @Positive
    private int quantity;
    @NotNull
    private BigDecimal totalPrice;
}
