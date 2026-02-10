package com.bank.account.manager.domain.ports.out;

import com.bank.account.manager.domain.model.Account;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Optional<Account> findById(String id);
    void save(Account account);
}
