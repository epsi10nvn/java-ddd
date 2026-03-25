package com.example.bankaccount.domain.model;

import java.util.Objects;

public final class AccountHolder {
    private final String fullName;
    private final String nationalId;

    public AccountHolder(String fullName, String nationalId) {
        this.fullName = requireText(fullName, "Full name cannot be null or empty");
        this.nationalId = requireText(nationalId, "National ID cannot be null or empty");
    }

    public String fullName() {
        return fullName;
    }

    public String nationalId() {
        return nationalId;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be null or empty");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AccountHolder that)) {
            return false;
        }

        return fullName.equals(that.fullName) && nationalId.equals(that.nationalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, nationalId);
    }

    @Override
    public String toString() {
        return "AccountHolder{" +
                "fullName='" + fullName + '\'' +
                ", nationalId='" + nationalId + '\'' +
                '}';
    }
}
