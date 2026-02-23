package com.example.Payment_Service.service;

import com.example.Payment_Service.dtos.CreatePaymentRequest;
import com.example.Payment_Service.dtos.PaymentResponse;
import com.example.Payment_Service.entity.Payment;
import com.example.Payment_Service.entity.enums.PaymentStatus;
import com.example.Payment_Service.exception.BusinessLogic;
import com.example.Payment_Service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentResponse createPayment(UUID id,  BigDecimal amount) {

        Payment payment = new Payment();
        payment.setOrderId(id);
        payment.setAmount(amount);
        payment.setPaymentMethod("Card");
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());
        Payment payment1  =paymentRepository.save(payment);
        System.out.println("id : "+ payment1.getId());
        PaymentResponse response=new PaymentResponse();
        response.setId(payment1.getId());
        response.setOrderId(payment1.getOrderId());
        response.setStatus("Card");
        response.setAmount(payment1.getAmount());
        return response;
    }

    public Payment markSuccess(UUID paymentId) {
        Payment payment = getPayment(paymentId);
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setUpdatedAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public Payment markFailed(UUID paymentId) {
        Payment payment = getPayment(paymentId);
        payment.setStatus(PaymentStatus.FAILED);
        payment.setUpdatedAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    private Payment getPayment(UUID id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessLogic("Payment not found"));
    }
}

