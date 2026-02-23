package com.example.Catalog_Service.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandling {
@ExceptionHandler(BusinessLogicException.class)
    public ResponseEntity<?> handleBusinessExc(BusinessLogicException ex){

    return ResponseEntity.badRequest().body(Map.of("message",ex.getMessage(),"timestamp", LocalDateTime.now()));
}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex){
    Map<String,String> error=new HashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(e->error.put(e.getField(),e.getDefaultMessage()));
  return ResponseEntity.badRequest().body(error);
}




}
