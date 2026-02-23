package com.example.Order_Service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class OrderExceptionHandling {
    @ExceptionHandler(OrderFailedException.class)
    public ResponseEntity<?> handleOrderFailed(OrderFailedException ex){
 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
