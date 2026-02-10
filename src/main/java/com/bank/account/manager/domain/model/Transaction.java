package com.bank.account.manager.domain.model;

import java.time.LocalDateTime;

public record Transaction(
        Long id,
        TransactionType type,
        Double amount,
        LocalDateTime transactionTimestamp
) {

    public enum TransactionType {
        DEPOSIT, WITHDRAWAL
    }
}
