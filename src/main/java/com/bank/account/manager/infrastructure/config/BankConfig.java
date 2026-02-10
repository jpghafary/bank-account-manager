package com.bank.account.manager.infrastructure.config;

import com.bank.account.manager.domain.ports.in.BankAccountUseCase;
import com.bank.account.manager.domain.ports.out.AccountRepository;
import com.bank.account.manager.service.BankService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankConfig {
    @Bean
    public BankAccountUseCase bankAccountUseCase(AccountRepository repository) {
        return new BankService(repository);
    }
}
