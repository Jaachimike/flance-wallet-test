package com.flance_app.flancetestapi.repository;

import com.flance_app.flancetestapi.models.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    List<BankAccount> findByWalletId(Long walletId);
}
