package com.flance_app.flancetestapi.service;

import com.flance_app.flancetestapi.dto.FundWalletRequest;
import com.flance_app.flancetestapi.enums.TransactionType;
import com.flance_app.flancetestapi.exceptions.BadRequestException;
import com.flance_app.flancetestapi.exceptions.ResourceNotFoundException;
import com.flance_app.flancetestapi.models.BankAccount;
import com.flance_app.flancetestapi.models.Transaction;
import com.flance_app.flancetestapi.models.Wallet;
import com.flance_app.flancetestapi.repository.BankAccountRepository;
import com.flance_app.flancetestapi.repository.TransactionRepository;
import com.flance_app.flancetestapi.service.payment.PaymentGateway;
import com.flance_app.flancetestapi.service.payment.PaymentGatewayFactory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final WalletService walletService;
    private final TransactionRepository transactionRepository;
    private final BankAccountRepository bankAccountRepository;
    private final PaymentGatewayFactory gatewayFactory;

    @Transactional
    public Transaction fundWallet(FundWalletRequest request) {
        try {
            // validate amount
            if (request.getAmount() == null ||
                    request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new BadRequestException("Funding amount must be greater than zero");
            }

            // validate wallet
            Wallet wallet = walletService.getWalletById(request.getWalletId());

            // validate bank account belongs to wallet
            BankAccount bankAccount = bankAccountRepository
                    .findByWalletId(request.getWalletId())
                    .stream()
                    .filter(acc ->
                            acc.getAccountNumber().equals(request.getAccountNumber())
                    )
                    .findFirst()
                    .orElseThrow(() ->
                            new BadRequestException(
                                    "Bank account not linked to this wallet"
                            )
                    );

            // get payment gateway
            PaymentGateway gateway =
                    gatewayFactory.getGateway(request.getPaymentGateway());

            // simulate payment
            gateway.processPayment(request.getAmount(), request.getAccountNumber());

            // update wallet balance
            wallet.setBalance(wallet.getBalance().add(request.getAmount()));


            // create transaction record
            Transaction tx = new Transaction();
            tx.setAmount(request.getAmount());
            tx.setType(TransactionType.CREDIT);
            tx.setWallet(wallet);

            return transactionRepository.save(tx);
        } catch (DataIntegrityViolationException e) {
            log.error("Database constraint violation: {}", e.getMessage());
            throw new BadRequestException("Transaction could not be saved due to data integrity violation");
        } catch (BadRequestException e) {
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error during wallet funding: {}", e.getMessage(), e);
            throw new BadRequestException("An unexpected error occurred while processing your request");
        }
    }

    public List<Transaction> getTransactions(Long walletId) {
        try {
            // Validate wallet exists
            walletService.getWalletById(walletId);
            return transactionRepository.findByWalletId(walletId);
        } catch (BadRequestException | ResourceNotFoundException e ) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching transactions for wallet {}: {}", walletId, e.getMessage(), e);
            throw new BadRequestException("Failed to retrieve transactions");
        }
    }
}
