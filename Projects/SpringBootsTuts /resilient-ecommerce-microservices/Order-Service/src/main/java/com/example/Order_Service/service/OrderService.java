package com.example.Order_Service.service;

import com.example.Order_Service.client.CatalogClient;
import com.example.Order_Service.client.PaymentClient;
import com.example.Order_Service.dtos.CreateOrderRequest;
import com.example.Order_Service.dtos.PaymentResponse;
import com.example.Order_Service.entity.OrderStuff;
import com.example.Order_Service.entity.enums.OrderStatus;
import com.example.Order_Service.exception.OrderFailedException;
import com.example.Order_Service.repository.OrderRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final PaymentService paymentService;
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;
    private final CatalogClient catalogClient;


    public OrderStuff createOrder(CreateOrderRequest request) {
        OrderStuff order = new OrderStuff();

        order.setProductId(request.getProductId());
        //order.setVendorId(request.getVendorId());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(request.getTotalPrice());
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        orderRepository.save(order); // ------> your order is created
        log.info("Creating order for productId={}", request.getProductId());


        catalogClient.reserveStock(
                request.getProductId(),
                request.getQuantity()
        );
        order.setStatus(OrderStatus.STOCK_RESERVED);
        log.info("Stock reserved for orderId={}", order.getId());
        orderRepository.save(order); //--->your product is reserved
        PaymentResponse payment =
                paymentService.createPayment
                        (
                                order.getId(),
                                order.getTotalPrice()
                        );
        //  System.out.println("id"+payment.getId());
        if (payment.getStatus().equals("Failed") ) {

                catalogClient.releaseStock(request.getProductId(), request.getQuantity());

            order.setStatus(OrderStatus.FAILED);
            orderRepository.save(order);

            log.error("Order failed for productId={} with error={}",
                    request.getProductId(),
                    "there is something error with payment service");
            throw new OrderFailedException("Your order is failed");

        }

        order.setPaymentId(payment.getId());
        order.setStatus(OrderStatus.COMPLETED);  //--->your order is completed
        log.info("Payment completed for orderId={}", order.getId());


        // 1️⃣ reserve stock


        // 2️⃣ create order


        // 3️⃣ create payment

        return orderRepository.save(order);
    }


}