package com.example.bankaccount.application.usecase;

import com.example.bankaccount.application.exception.AccountNotFoundException;
import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;
import com.example.bankaccount.domain.model.Money;
import com.example.bankaccount.domain.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public final class WithdrawUseCase {
    private final BankAccountRepository repository;

    public WithdrawUseCase(BankAccountRepository repository) {
        this.repository = repository;
    }

    public void execute(AccountId accountId, BigDecimal amount) {
        BankAccount account = repository.findById(accountId)
                        .orElseThrow(() -> new AccountNotFoundException(accountId));

        account.withdraw(Money.of(amount));
        repository.save(account);
    }
}
