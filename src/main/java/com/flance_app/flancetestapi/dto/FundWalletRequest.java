package com.flance_app.flancetestapi.dto;

import com.flance_app.flancetestapi.enums.PaymentGatewayType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FundWalletRequest {
    @NotNull(message = "Wallet ID is required")
    private Long walletId;

    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotNull(message = "Payment Gateway is required")
    private PaymentGatewayType paymentGateway;
}
