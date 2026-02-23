package com.example.Order_Service.service;


import com.example.Order_Service.client.PaymentClient;
import com.example.Order_Service.dtos.PaymentResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {
    //private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
    private  final PaymentClient paymentClient;
    @Retry(name = "paymentService")
    @CircuitBreaker(name = "paymentService",fallbackMethod = "paymentFallback")
    public PaymentResponse createPayment(UUID id, BigDecimal totalPrice){
        return paymentClient.createPayment(id,totalPrice);
    }
    PaymentResponse paymentFallback(UUID id, BigDecimal totalPrice,Throwable ex){

        log.warn("Payment service is down, fallback executed");
       // throw new RuntimeException(  "Payment service is currently unavailable. Try again later.");
    return new PaymentResponse(null,null,"Failed",null);
    }
}
