package com.bank.account.manager.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor(force = true)
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    private String type;
    private Double amount;
    private LocalDateTime transactionTimestamp;

    @ManyToOne
    @JoinColumn(name = "account_number")
    private AccountEntity account;

}
