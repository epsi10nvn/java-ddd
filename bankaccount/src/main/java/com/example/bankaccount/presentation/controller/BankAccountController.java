package com.example.bankaccount.presentation.controller;

import com.example.bankaccount.application.dto.request.DepositRequest;
import com.example.bankaccount.application.dto.request.OpenAccountRequest;
import com.example.bankaccount.application.dto.request.WithdrawRequest;
import com.example.bankaccount.application.dto.response.OpenAccountResponse;
import com.example.bankaccount.application.usecase.CloseAccountUseCase;
import com.example.bankaccount.application.usecase.DepositUseCase;
import com.example.bankaccount.application.usecase.OpenAccountUseCase;
import com.example.bankaccount.application.usecase.WithdrawUseCase;
import com.example.bankaccount.domain.model.AccountId;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final OpenAccountUseCase openAccountUseCase;
    private final DepositUseCase depositUseCase;
    private final WithdrawUseCase withdrawUseCase;
    private final CloseAccountUseCase closeAccountUseCase;

    public BankAccountController(
            OpenAccountUseCase openAccountUseCase,
            DepositUseCase depositUseCase,
            WithdrawUseCase withdrawUseCase,
            CloseAccountUseCase closeAccountUseCase
    ) {
        this.openAccountUseCase = openAccountUseCase;
        this.depositUseCase = depositUseCase;
        this.withdrawUseCase = withdrawUseCase;
        this.closeAccountUseCase = closeAccountUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OpenAccountResponse open(@Valid @RequestBody OpenAccountRequest request) {
        return OpenAccountResponse.from(openAccountUseCase.execute(request));
    }

    @PostMapping("/{id}/deposit")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deposit(@PathVariable String id, @Valid @RequestBody DepositRequest request) {
        depositUseCase.execute(toAccountId(id), request.amount());
    }

    @PostMapping("/{id}/withdraw")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void withdraw(@PathVariable String id, @Valid @RequestBody WithdrawRequest request) {
        withdrawUseCase.execute(toAccountId(id), request.amount());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void close(@PathVariable String id) {
        closeAccountUseCase.execute(toAccountId(id));
    }

    private AccountId toAccountId(String rawId) {
        return AccountId.of(UUID.fromString(rawId));
    }
}
