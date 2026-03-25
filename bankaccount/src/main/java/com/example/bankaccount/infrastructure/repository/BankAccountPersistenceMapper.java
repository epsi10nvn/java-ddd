package com.example.bankaccount.infrastructure.repository;

import com.example.bankaccount.domain.model.AccountHolder;
import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;
import com.example.bankaccount.domain.model.Money;
import com.example.bankaccount.infrastructure.repository.jpa.AccountHolderEmbeddable;
import com.example.bankaccount.infrastructure.repository.jpa.BankAccountJpaEntity;
import com.example.bankaccount.infrastructure.repository.jpa.MoneyEmbeddable;
import org.springframework.stereotype.Component;

@Component
public class BankAccountPersistenceMapper {

    public BankAccountJpaEntity toJpaEntity(BankAccount domain) {
        BankAccountJpaEntity entity = new BankAccountJpaEntity();
        entity.setId(domain.id().value());
        entity.setHolder(new AccountHolderEmbeddable(domain.holder().fullName(), domain.holder().nationalId()));
        entity.setBalance(new MoneyEmbeddable(domain.balance().toBigDecimal()));
        entity.setStatus(domain.status());
        entity.setCreatedAt(domain.createdAt());
        return entity;
    }

    public BankAccount toDomain(BankAccountJpaEntity entity) {
        return BankAccount.rehydrate(
                AccountId.of(entity.getId()),
                new AccountHolder(entity.getHolder().getFullName(), entity.getHolder().getNationalId()),
                Money.of(entity.getBalance().getAmount()),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
