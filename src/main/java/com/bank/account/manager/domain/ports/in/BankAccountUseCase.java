package com.bank.account.manager.domain.ports.in;

import com.bank.account.manager.domain.model.BankStatement;

public interface BankAccountUseCase {
    void deposit(String accountNumber, Double amount);
    void withdraw(String accountNumber, Double amount);
    BankStatement getStatement(String accountNumber);
}
