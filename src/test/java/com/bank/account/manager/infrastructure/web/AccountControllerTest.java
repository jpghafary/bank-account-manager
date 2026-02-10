package com.bank.account.manager.infrastructure.web;

import com.bank.account.manager.domain.ports.in.BankAccountUseCase;
import com.bank.account.manager.domain.ports.out.AccountRepository;
import com.bank.account.manager.infrastructure.web.controller.AccountController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AccountController.class)
class AccountControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BankAccountUseCase bankAccountUseCase;

    @MockBean
    private AccountRepository accountRepository;

    @Test
    void should_Return_200_On_Valid_Withdrawal() throws Exception {
        mockMvc.perform(post("/api/accounts/FR123/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("100.0"))
                .andExpect(status().isOk());
    }

    @Test
    void should_Return_200_On_Valid_Deposit() throws Exception {
        mockMvc.perform(post("/api/accounts/FR123/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("50.0"))
                .andExpect(status().isOk());
    }

    @Test
    void should_Return_200_On_Get_Statement() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/accounts/FR123/statement")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
