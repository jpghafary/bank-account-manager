package com.bank.account.manager.domain.model;

import com.bank.account.manager.domain.exception.OverDraftLimitReachedException;
import com.bank.account.manager.domain.validation.AmountValidation;
import com.bank.account.manager.domain.validation.DomainValidator;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.bank.account.manager.domain.model.Transaction.TransactionType.DEPOSIT;
import static com.bank.account.manager.domain.model.Transaction.TransactionType.WITHDRAWAL;
import static java.time.LocalDateTime.now;
import static java.util.Comparator.comparing;

@Getter
public class Account {
    private final String id;
    private Double balance;
    private final Double overdraftLimit;
    private final List<Transaction> transactions;

    private final DomainValidator<Double> amountValidator = new AmountValidation();

    public Account(String id, Double balance, Double overdraftLimit, List<Transaction> transactions) {
        this.id = id;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
        this.transactions = transactions != null ? new ArrayList<>(transactions) : new ArrayList<>();
    }

    public void deposit(Double amount) {
        amountValidator.validate(amount);
        this.balance += amount;
        this.transactions.add(
                new Transaction(null, DEPOSIT, amount, now())
        );
    }

    public void withdraw(Double amount) {
        if (amount > (balance + overdraftLimit)) {
            throw new OverDraftLimitReachedException("Retrait refusé : dépassement du découvert autorisé!");
        }
        this.balance -= amount;
        this.transactions.add(
                new Transaction(null ,WITHDRAWAL, amount, now())
        );
    }

    public List<Transaction> getTransactions() {
        return transactions.stream()
                .sorted(comparing(Transaction::transactionTimestamp).reversed())
                .toList();
    }

}
