package com.example.bankaccount.application.dto.response;

import com.example.bankaccount.domain.model.AccountId;

import java.util.UUID;

public record OpenAccountResponse(UUID accountId) {
    public static OpenAccountResponse from(AccountId id) {
        return new OpenAccountResponse(id.value());
    }
}
