package com.bank.account.manager.infrastructure.persistence;

import com.bank.account.manager.domain.model.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@Import({AccountPersistenceAdapter.class, AccountMapperImpl.class})
public class AccountPersistenceAdapterTest {
    @Autowired
    private AccountPersistenceAdapter adapter;

    @Test
    void should_Persist_And_Load_Account() {
        Account account = new Account("FR123", 500.0, 0.0, null);
        adapter.save(account);

        Account savedAccount = adapter.findById("FR123").orElse(null);

        assertNotNull(savedAccount);
        assertEquals(500.0, savedAccount.getBalance());
    }
}
