package com.bank.account.manager.infrastructure.web.controller;

import com.bank.account.manager.domain.model.BankStatement;
import com.bank.account.manager.domain.ports.in.BankAccountUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final BankAccountUseCase useCase;

    @PostMapping("/{id}/deposit")
    public void deposit(@PathVariable String id, @RequestBody Double amount) {
        useCase.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public void withdraw(@PathVariable String id, @RequestBody Double amount) {
        useCase.withdraw(id, amount);
    }

    @GetMapping("/{id}/statement")
    public ResponseEntity<BankStatement> getMonthlyStatement(@PathVariable String id) {
        return ResponseEntity.ok(useCase.getStatement(id));
    }
}
