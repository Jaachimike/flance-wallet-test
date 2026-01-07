package com.flance_app.flancetestapi.service.payment;

import java.math.BigDecimal;

public interface PaymentGateway {
    void processPayment(BigDecimal amount, String accountNumber);
}
