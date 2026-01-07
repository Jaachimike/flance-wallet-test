package com.flance_app.flancetestapi.service.payment;


import com.flance_app.flancetestapi.enums.PaymentGatewayType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class PaymentGatewayFactory {
    private final FlutterwaveGateway flutterwaveGateway;
    private final PaystackGateway paystackGateway;

    public PaymentGateway getGateway(PaymentGatewayType type) {
        return switch (type) {
            case FLUTTERWAVE -> flutterwaveGateway;
            case PAYSTACK -> paystackGateway;
        };
    }
}
