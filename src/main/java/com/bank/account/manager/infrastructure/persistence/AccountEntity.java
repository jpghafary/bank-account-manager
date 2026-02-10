package com.bank.account.manager.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accounts")
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class AccountEntity {
    @Id
    private String accountNumber;
    private Double balance;
    private Double overdraftLimit;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "account")
    private List<TransactionEntity> transactions = new ArrayList<>();
}
