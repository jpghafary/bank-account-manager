package com.bank.account.manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.bank.account.manager")
@EnableAutoConfiguration
public class BankAccountManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankAccountManagerApplication.class, args);
    }
}
