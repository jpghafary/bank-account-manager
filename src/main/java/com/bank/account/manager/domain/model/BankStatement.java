package com.bank.account.manager.domain.model;

import java.util.List;

public record BankStatement(
        String accountNumber,
        Double currentAmount,
        List<Transaction> transactions
) {

}
