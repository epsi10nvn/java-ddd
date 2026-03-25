package com.example.bankaccount.domain.model;

import com.example.bankaccount.domain.exception.InsufficientBalanceException;
import com.example.bankaccount.domain.exception.InvalidAccountOperationException;

import java.time.Instant;
import java.util.Objects;

public final class BankAccount {
    private final AccountId id;
    private final AccountHolder holder;
    private final Instant createdAt;
    private Money balance;
    private AccountStatus status;

    private BankAccount(
            AccountId id,
            AccountHolder holder,
            Money balance,
            AccountStatus status,
            Instant createdAt
    ) {
        this.id = Objects.requireNonNull(id, "Account ID cannot be null");
        this.holder = Objects.requireNonNull(holder, "Account holder cannot be null");
        this.balance = Objects.requireNonNull(balance, "Balance cannot be null");
        this.status = Objects.requireNonNull(status, "Account status cannot be null");
        this.createdAt = Objects.requireNonNull(createdAt, "Creation time cannot be null");
    }

    public static BankAccount open(AccountId id, AccountHolder holder, Money initialBalance) {
        Objects.requireNonNull(initialBalance, "Initial balance cannot be null");
        return new BankAccount(id, holder, initialBalance, AccountStatus.ACTIVE, Instant.now());
    }

    public static BankAccount rehydrate(
            AccountId id,
            AccountHolder holder,
            Money balance,
            AccountStatus status,
            Instant createdAt
    ) {
        return new BankAccount(id, holder, balance, status, createdAt);
    }

    public void deposit(Money amount) {
        Objects.requireNonNull(amount, "Deposit amount cannot be null");
        assertMayMoveFunds();
        if (!amount.isGreaterThan(Money.ZERO)) {
            throw new InvalidAccountOperationException("Deposit amount must be greater than zero");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(Money amount) {
        Objects.requireNonNull(amount, "Withdrawal amount cannot be null");
        assertMayMoveFunds();
        if (!amount.isGreaterThan(Money.ZERO)) {
            throw new InvalidAccountOperationException("Withdrawal amount must be greater than zero");
        }
        if (amount.isGreaterThan(this.balance)) {
            throw new InsufficientBalanceException();
        }
        this.balance = this.balance.subtract(amount);
    }

    public void freeze() {
        assertNotClosed();
        if (status != AccountStatus.ACTIVE) {
            throw new InvalidAccountOperationException("Only active accounts can be frozen");
        }
        this.status = AccountStatus.FROZEN;
    }

    public void unfreeze() {
        assertNotClosed();
        if (status != AccountStatus.FROZEN) {
            throw new InvalidAccountOperationException("Only frozen accounts can be unfrozen");
        }
        this.status = AccountStatus.ACTIVE;
    }

    public void close() {
        if (status == AccountStatus.CLOSED) {
            throw new InvalidAccountOperationException("Account is already closed");
        }
        this.status = AccountStatus.CLOSED;
    }

    private void assertMayMoveFunds() {
        assertNotClosed();
        if (status == AccountStatus.FROZEN) {
            throw new InvalidAccountOperationException("Account is closed");
        }
    }

    private void assertNotClosed() {
        if (status == AccountStatus.CLOSED) {
            throw new InvalidAccountOperationException("Account is closed");
        }
    }

    public AccountId id() {
        return id;
    }

    public AccountHolder holder() {
        return holder;
    }

    public Money balance() {
        return balance;
    }

    public AccountStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BankAccount that)) {
            return false;
        }
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
