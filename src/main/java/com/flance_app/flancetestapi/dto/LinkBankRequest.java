package com.flance_app.flancetestapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LinkBankRequest {
    @NotNull(message = "Wallet ID is required")
    private Long walletId;

    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    @NotBlank(message = "Account Name is required")
    private String accountName;

    @NotBlank(message = "Bank is required")
    private String bank;
}
