package com.example.bankaccount.infrastructure.repository.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class MoneyEmbeddable {

    @Column(name = "balance", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    protected MoneyEmbeddable() {
        // JPA only
    }

    public MoneyEmbeddable(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
