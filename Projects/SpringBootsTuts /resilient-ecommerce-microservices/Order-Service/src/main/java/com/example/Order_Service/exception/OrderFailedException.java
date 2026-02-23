package com.example.Order_Service.exception;

public class OrderFailedException extends RuntimeException{
    public  OrderFailedException(String msg){
        super(msg);
    }
}
