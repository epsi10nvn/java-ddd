package com.example.bankaccount.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataBankAccountJpaRepository extends JpaRepository<BankAccountJpaEntity, UUID> {

    List<BankAccountJpaEntity> findByHolderNationalId(String nationalId);
}
