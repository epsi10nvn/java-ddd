package com.example.bankaccount.infrastructure.repository.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class AccountHolderEmbeddable {

    @Column(name = "holder_full_name", nullable = false)
    private String fullName;

    @Column(name = "holder_national_id", nullable = false)
    private String nationalId;

    protected AccountHolderEmbeddable() {
        // JPA only
    }

    public AccountHolderEmbeddable(String fullName, String nationalId) {
        this.fullName = fullName;
        this.nationalId = nationalId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNationalId() {
        return nationalId;
    }
}
