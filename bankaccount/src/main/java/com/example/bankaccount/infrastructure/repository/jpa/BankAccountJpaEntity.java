package com.example.bankaccount.infrastructure.repository.jpa;


import com.example.bankaccount.domain.model.AccountStatus;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "bank_accounts")
public class BankAccountJpaEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "fullName", column = @Column(name = "holder_full_name", nullable = false)),
            @AttributeOverride(name = "nationalId", column = @Column(name = "holder_national_id", nullable = false))
    })
    private AccountHolderEmbeddable holder;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "balance", nullable = false, precision = 19, scale = 2))
    private MoneyEmbeddable balance;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 16)
    private AccountStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public BankAccountJpaEntity() {
        // JPA only
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public AccountHolderEmbeddable getHolder() {
        return holder;
    }

    public void setHolder(AccountHolderEmbeddable holder) {
        this.holder = holder;
    }

    public MoneyEmbeddable getBalance() {
        return balance;
    }

    public void setBalance(MoneyEmbeddable balance) {
        this.balance = balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
