package com.example.bankaccount.infrastructure.repository;

import com.example.bankaccount.domain.model.AccountHolder;
import com.example.bankaccount.domain.model.AccountId;
import com.example.bankaccount.domain.model.BankAccount;
import com.example.bankaccount.domain.model.Money;
import com.example.bankaccount.domain.repository.BankAccountRepository;
import com.example.bankaccount.infrastructure.repository.jpa.SpringDataBankAccountJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BankAccountRepositoryJpaAdapter implements BankAccountRepository {

    private final SpringDataBankAccountJpaRepository jpaRepository;
    private final BankAccountPersistenceMapper mapper;

    public BankAccountRepositoryJpaAdapter(
            SpringDataBankAccountJpaRepository jpaRepository,
            BankAccountPersistenceMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public BankAccount save(BankAccount account) {
        return mapper.toDomain(jpaRepository.save(mapper.toJpaEntity(account)));
    }

    @Override
    public Optional<BankAccount> findById(AccountId id) {
        return jpaRepository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<BankAccount> findByHolderNationalId(String nationalId) {
        return jpaRepository.findByHolderNationalId(nationalId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
