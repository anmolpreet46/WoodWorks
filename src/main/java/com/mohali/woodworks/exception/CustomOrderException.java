package com.mohali.woodworks.exception;

public class CustomOrderException extends RuntimeException{
    public CustomOrderException(String customerMessage){
        super(customerMessage);
    }
}
