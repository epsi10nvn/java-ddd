package com.example.bankaccount.domain.exception;

public final class InsufficientBalanceException extends DomainException {
    public InsufficientBalanceException() {
        super("Insufficient balance for withdrawal");
    }
}
