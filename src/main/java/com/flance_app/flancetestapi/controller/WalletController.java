package com.flance_app.flancetestapi.controller;

import com.flance_app.flancetestapi.dto.ApiResponse;
import com.flance_app.flancetestapi.dto.CreateWalletRequest;
import com.flance_app.flancetestapi.dto.FundWalletRequest;
import com.flance_app.flancetestapi.dto.LinkBankRequest;
import com.flance_app.flancetestapi.models.BankAccount;
import com.flance_app.flancetestapi.models.Transaction;
import com.flance_app.flancetestapi.models.Wallet;
import com.flance_app.flancetestapi.service.BankAccountService;
import com.flance_app.flancetestapi.service.TransactionService;
import com.flance_app.flancetestapi.service.WalletService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wallets")
@Validated
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;
    private final BankAccountService bankAccountService;
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Wallet>> createWallet(@Valid @RequestBody CreateWalletRequest request) {
        Wallet wallet = walletService.createWallet(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Wallet created successfully",
                        HttpStatus.CREATED.value(),
                        wallet
                ));
    }

    @GetMapping("/email")
    public ResponseEntity<ApiResponse<Wallet>> getWalletByEmail(@RequestParam(required = false)
                                                                    @NotBlank(message = "Email is required")
                                                                    @Email(message = "Invalid email format")
                                                                    String email) {
        Wallet wallet = walletService.getWalletByEmail(email);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Wallet retrieved successfully",
                        HttpStatus.OK.value(),
                        wallet
                )
        );
    }

    @PostMapping("/bank")
    public ResponseEntity<ApiResponse<BankAccount>> linkBank(@Valid @RequestBody LinkBankRequest request) {
        BankAccount linkedBankAccount = bankAccountService.linkBankAccount(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Account linked to wallet successfully",
                        HttpStatus.OK.value(),
                        linkedBankAccount
                )
        );
    }

    @GetMapping("/banks")
    public ResponseEntity<ApiResponse<List<BankAccount>>> getWalletBanks(@RequestParam(required = false)
                                                                             @NotNull(message = "Wallet ID is required")
                                                                             Long walletId) {
        List<BankAccount> walletBanks = bankAccountService.getBanksByWallet(walletId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Wallet banks fetched successfully",
                        HttpStatus.OK.value(),
                        walletBanks
                )
        );
    }

    @PostMapping("/fund")
    public ResponseEntity<ApiResponse<Transaction>> fundWallet(@Valid @RequestBody FundWalletRequest request) {
        Transaction transaction = transactionService.fundWallet(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Wallet funded successfully",
                        HttpStatus.OK.value(),
                        transaction
                )
        );
    }

    @GetMapping("/transactions")
    public ResponseEntity<ApiResponse<List<Transaction>>> getWalletTransactions(@RequestParam(required = false)
                                                                                    @NotNull(message = "Wallet ID is required")
                                                                                    Long walletId) {
        List<Transaction> transactions =
                transactionService.getTransactions(walletId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Transactions retrieved successfully",
                        HttpStatus.OK.value(),
                        transactions
                )
        );
    }
}
