package com.example.bankaccount.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OpenAccountRequest(
    @NotBlank String fullName,
    @NotBlank String nationalId,
    @NotNull BigDecimal initialDeposit
) {}
