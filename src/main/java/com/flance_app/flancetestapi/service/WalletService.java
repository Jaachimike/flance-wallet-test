package com.flance_app.flancetestapi.service;

import com.flance_app.flancetestapi.dto.CreateWalletRequest;
import com.flance_app.flancetestapi.exceptions.BadRequestException;
import com.flance_app.flancetestapi.exceptions.ResourceNotFoundException;
import com.flance_app.flancetestapi.models.Wallet;
import com.flance_app.flancetestapi.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    public Wallet createWallet(CreateWalletRequest request) {
        try {
        walletRepository.findByEmail(request.getEmail())
                .ifPresent(w -> {
                    throw new BadRequestException(
                            "Wallet already exists for email: " + request.getEmail()
                    );
                });

        Wallet wallet = new Wallet();
        wallet.setEmail(request.getEmail());
        wallet.setPhoneNumber(request.getPhoneNumber());

        return walletRepository.save(wallet);
        } catch (DataIntegrityViolationException e) {
            log.error("Database constraint violation while creating wallet: {}", e.getMessage());
            throw new BadRequestException("Wallet with this email or phone number already exists");
        } catch (BadRequestException e) {
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error creating wallet for email {}: {}",
                    request.getEmail(), e.getMessage(), e);
            throw new BadRequestException("Failed to create wallet due to an unexpected error");
        }
    }

    public Wallet getWalletByEmail(String email) {
        try {
            return walletRepository.findByEmail(email)
                    .orElseThrow(() ->    new ResourceNotFoundException(
                            "Wallet not found for email: " + email
                    ));
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching wallet by email {}: {}", email, e.getMessage(), e);
            throw new BadRequestException("Failed to retrieve wallet");
        }
    }

    public Wallet getWalletById(Long id) {
        try {
            return walletRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Wallet not found with id: " + id
                            ));
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching wallet by id {}: {}", id, e.getMessage(), e);
            throw new BadRequestException("Failed to retrieve wallet");
        }
    }
}
