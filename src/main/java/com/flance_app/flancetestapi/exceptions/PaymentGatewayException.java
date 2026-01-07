package com.flance_app.flancetestapi.exceptions;

public class PaymentGatewayException extends RuntimeException{
    public PaymentGatewayException(String message) {
        super(message);
    }
}
