package com.bank.account.manager.domain.model;

import com.bank.account.manager.domain.exception.OverDraftLimitReachedException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.bank.account.manager.domain.model.Transaction.TransactionType.WITHDRAWAL;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
    @Test
    void should_Deposit_Money() {
        var account = new Account("FR123", 100.0, 0.0, null);
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance());
    }

    @Test
    void should_Withdraw_Money_When_Balance_Is_Sufficient() {
        var account = new Account("FR123", 100.0, 0.0, null);
        account.withdraw(40.0);
        assertEquals(60.0, account.getBalance());
    }

    @Test
    void should_Throw_Exception_When_Withdrawal_Exceeds_Balance() {
        var account = new Account("FR123", 100.0, 0.0, null);

        Exception exception = assertThrows(OverDraftLimitReachedException.class, () -> {
            account.withdraw(150.0);
        });

        assertEquals("Retrait refusé : dépassement du découvert autorisé!", exception.getMessage());
    }

    @Test
    void should_Allow_Withdraw_With_Overdraft() {
        var account = new Account("FR123", 100.0, 50.0, null);

        account.withdraw(130.0);

        assertEquals(-30.0, account.getBalance());
    }

    @Test
    void should_Refuse_Withdraw_Exceeding_Overdraft() {
        var account = new Account("FR123", 100.0, 50.0, null);

        assertThrows(OverDraftLimitReachedException.class, () -> {
            account.withdraw(160.0);
        });
    }

    @Test
    void should_return_transactions_in_reverse_chronological_order() throws InterruptedException {
        var account = new Account("FR123", 100.0, 0.0, null);
        account.deposit(50.0);
        Thread.sleep(100);
        account.withdraw(20.0);

        var statement = new BankStatement(
                account.getId(),
                account.getBalance(),
                account.getTransactions()
        );

        assertEquals(WITHDRAWAL, statement.transactions().get(0).type());

        assertTrue(
                statement.transactions().get(0).transactionTimestamp()
                        .isAfter(statement.transactions().get(1).transactionTimestamp()),
                "La transaction à l'index 0 devrait être plus récente que celle à l'index 1"
        );

    }
}
