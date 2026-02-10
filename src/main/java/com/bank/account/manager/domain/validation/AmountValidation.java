package com.bank.account.manager.domain.validation;

public class AmountValidation implements DomainValidator<Double> {
    @Override
    public void validate(Double amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }
}
