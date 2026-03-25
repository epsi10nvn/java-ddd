package com.example.bankaccount.application.usecase;

import com.example.bankaccount.application.dto.request.OpenAccountRequest;
import com.example.bankaccount.domain.model.AccountHolder;
import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;
import com.example.bankaccount.domain.model.Money;
import com.example.bankaccount.domain.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

@Service
public final class OpenAccountUseCase {
    private final BankAccountRepository repository;

    public OpenAccountUseCase(BankAccountRepository repository) {
        this.repository = repository;
    }

    public AccountId execute(OpenAccountRequest request) {
        AccountId id = AccountId.generate();
        AccountHolder holder = new AccountHolder(request.fullName(), request.nationalId());
        Money initialBalance = Money.of(request.initialDeposit());

        BankAccount account = BankAccount.open(id, holder, initialBalance);
        return repository.save(account).id();
    }
}
