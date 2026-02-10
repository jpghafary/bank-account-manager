package com.bank.account.manager.service;

import com.bank.account.manager.domain.model.Account;
import com.bank.account.manager.domain.model.BankStatement;
import com.bank.account.manager.domain.ports.in.BankAccountUseCase;
import com.bank.account.manager.domain.ports.out.AccountRepository;
import com.bank.account.manager.domain.exception.AccountNotFoundException;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class BankService implements BankAccountUseCase {
    private final AccountRepository repository;

    @Override
    public void deposit(String accountNumber, Double amount) {
        var account = loadAccount(accountNumber);
        account.deposit(amount);
        repository.save(account);
    }

    @Override
    public void withdraw(String accountNumber, Double amount) {
        var account = loadAccount(accountNumber);
        account.withdraw(amount); // La règle métier est ici !
        repository.save(account);
    }

    @Override
    public BankStatement getStatement(String accountNumber) {
        var account = loadAccount(accountNumber);
        return new BankStatement(account.getId(), account.getBalance(), account.getTransactions());
    }

    private Account loadAccount(String accountNumber) {
        return repository.findById(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Compte introuvable!"));
    }
}
