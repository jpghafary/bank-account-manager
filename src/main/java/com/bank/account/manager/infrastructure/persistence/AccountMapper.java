package com.bank.account.manager.infrastructure.persistence;

import com.bank.account.manager.domain.model.Account;
import com.bank.account.manager.domain.model.Transaction;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", collectionMappingStrategy = CollectionMappingStrategy.TARGET_IMMUTABLE)
public interface AccountMapper {

    @Mapping(target = "id", source = "accountNumber")
    Account toDomain(AccountEntity entity);

    @Mapping(target = "accountNumber", source = "id")
    @Mapping(target = "transactions", source = "transactions")
    AccountEntity toEntity(Account domain);

    @Mapping(target = "transactionTimestamp", source = "transactionTimestamp")
    @Mapping(target = "type", source = "type")
    Transaction toDomain(TransactionEntity entity);

    @Mapping(target = "transactionTimestamp", source = "transactionTimestamp")
    @Mapping(target = "type", expression = "java(transaction.type().toString())")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "account", ignore = true) // Géré manuellement ou via @AfterMapping pour éviter la circularité
    TransactionEntity toEntity(Transaction transaction);
}
