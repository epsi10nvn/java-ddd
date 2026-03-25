package com.example.bankaccount.domain.exception;

public final class InvalidAccountOperationException extends DomainException {
    public InvalidAccountOperationException(String message) {
        super(message);
    }
}
