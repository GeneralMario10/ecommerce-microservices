package com.example.Payment_Service.exception;

public class BusinessLogic extends RuntimeException{
    public BusinessLogic(String msg){
        super(msg);
    }
}
