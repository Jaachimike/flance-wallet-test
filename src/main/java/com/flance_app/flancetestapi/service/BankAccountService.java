package com.flance_app.flancetestapi.service;

import com.flance_app.flancetestapi.dto.LinkBankRequest;
import com.flance_app.flancetestapi.exceptions.BadRequestException;
import com.flance_app.flancetestapi.models.BankAccount;
import com.flance_app.flancetestapi.models.Wallet;
import com.flance_app.flancetestapi.repository.BankAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final WalletService walletService;

    public BankAccount linkBankAccount(LinkBankRequest request) {
        try {
        // validate wallet exists
        Wallet wallet = walletService.getWalletById(request.getWalletId());

        BankAccount account = new BankAccount();
        account.setAccountNumber(request.getAccountNumber());
        account.setAccountName(request.getAccountName());
        account.setBank(request.getBank());
        account.setWallet(wallet);

        return bankAccountRepository.save(account);
        } catch (DataIntegrityViolationException e) {
            throw new BadRequestException(
                    "Unable to link bank account. Bank account with this account number and bank already exists."
            );
        }
    }

    public List<BankAccount> getBanksByWallet(Long walletId) {
    try {
        // validate wallet exists
        walletService.getWalletById(walletId);

        return bankAccountRepository.findByWalletId(walletId);

    } catch (DataIntegrityViolationException e) {
        throw new BadRequestException("Unable to get wallet banks.");
    }
    }
}
