package com.bank.account.manager.infrastructure.persistence;

import com.bank.account.manager.domain.model.Account;
import com.bank.account.manager.domain.ports.out.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountRepository {
    private final SpringDataAccountRepository jpaRepo;
    private final AccountMapper accountMapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<Account> findById(String accountNumber) {
        return jpaRepo.findById(accountNumber)
                .map(accountMapper::toDomain);
    }

    @Override
    @Transactional
    public void save(Account account) {
        var entity = jpaRepo.findById(account.getId())
                .orElseGet(() -> {
                    AccountEntity newEntity = new AccountEntity();
                    newEntity.setAccountNumber(account.getId());
                    return newEntity;
                });

        entity.setBalance(account.getBalance());
        entity.setOverdraftLimit(account.getOverdraftLimit());

        account.getTransactions().stream()
                .filter(t -> t.id() == null)
                .map(accountMapper::toEntity)
                .forEach(transactionEntity -> {
                    transactionEntity.setAccount(entity);
                    entity.getTransactions().add(transactionEntity);
                });

        jpaRepo.save(entity);
    }
}
