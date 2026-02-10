package com.bank.account.manager.service;

import com.bank.account.manager.domain.model.Account;
import com.bank.account.manager.domain.ports.out.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

public class BankServiceTest {
    private AccountRepository repository;
    private BankService bankService;

    @BeforeEach
    void setUp() {
        repository = mock(AccountRepository.class);
        bankService = new BankService(repository);
    }

    @Test
    void execute_Withdraw_Should_Save_Account_When_Successful() {
        // GIVEN
        Account account = new Account("FR123", 200.0, 0.0, null);
        when(repository.findById(any(String.class))).thenReturn(Optional.of(account));

        // WHEN
        bankService.withdraw("FR123", 50.0);

        // THEN
        verify(repository, times(1)).save(any(Account.class));
    }
}
