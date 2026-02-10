package com.bank.account.manager.domain.validation;

public interface DomainValidator<T> {
    void validate(T entity);
}
