package com.flance_app.flancetestapi.service.payment;

import com.flance_app.flancetestapi.exceptions.PaymentGatewayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class FlutterwaveGateway implements PaymentGateway {
    private static final Logger log = LoggerFactory.getLogger(FlutterwaveGateway.class);

    @Override
    public void processPayment(BigDecimal amount, String accountNumber) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentGatewayException(
                    "Flutterwave payment failed: invalid amount"
            );
        }


        log.info("Simulating Flutterwave payment of {} from account {}", amount, accountNumber);
    }
}
