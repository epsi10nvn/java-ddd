package com.example.bankaccount.application.usecase;

import com.example.bankaccount.application.exception.AccountNotFoundException;
import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;
import com.example.bankaccount.domain.repository.BankAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CloseAccountUseCase {

    private final BankAccountRepository repository;

    public CloseAccountUseCase(BankAccountRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(AccountId accountId) {
        BankAccount account = repository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        account.close();
        repository.save(account);
    }
}
