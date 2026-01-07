package com.flance_app.flancetestapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateWalletRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email ;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
}
