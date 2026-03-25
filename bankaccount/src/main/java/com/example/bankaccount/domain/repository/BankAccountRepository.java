package com.example.bankaccount.domain.repository;

import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;

import java.util.List;
import java.util.Optional;

public interface BankAccountRepository {
    BankAccount save(BankAccount bankAccount);

    Optional<BankAccount> findById(AccountId accountId);

    List<BankAccount> findByHolderNationalId(String nationalId);
}
