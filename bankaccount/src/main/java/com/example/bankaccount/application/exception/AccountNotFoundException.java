package com.example.bankaccount.application.exception;

import com.example.bankaccount.domain.model.AccountId;

public final class AccountNotFoundException extends RuntimeException {
    private final AccountId accountId;

    public AccountNotFoundException(AccountId accountId) {
        super("Account not found: " + accountId);
        this.accountId = accountId;
    }

    public AccountId getAccountId() {
        return accountId;
    }
}
