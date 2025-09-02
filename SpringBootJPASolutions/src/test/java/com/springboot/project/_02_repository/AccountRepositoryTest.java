package com.springboot.project._02_repository;

import com.springboot.project._01_model.Account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(locations = "classpath:application.properties")
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class AccountRepositoryTest {

    @Autowired
    private AccountRepository accountRepository;

    private Account testAccount;

    @BeforeEach
    void setUp() {
        // Prepare a test Account
        testAccount = new Account(null, "john_doe", "secret123");
    }

    @Test
    void testCreateAccount() {
        Account savedAccount = accountRepository.save(testAccount);

        assertThat(savedAccount.getId()).isNotNull();
        assertThat(savedAccount.getUsername()).isEqualTo("john_doe");
    }

    @Test
    void testReadAccount() {
        Account savedAccount = accountRepository.save(testAccount);
        Optional<Account> foundAccount = accountRepository.findById(savedAccount.getId());

        assertThat(foundAccount).isPresent();
        assertThat(foundAccount.get().getUsername()).isEqualTo("john_doe");
    }

    @Test
    void testUpdateAccount() {
        Account savedAccount = accountRepository.save(testAccount);
        savedAccount.setPassword("newPassword123");
        Account updatedAccount = accountRepository.save(savedAccount);

        assertThat(updatedAccount.getPassword()).isEqualTo("newPassword123");
    }

    @Test
    void testDeleteAccount() {
        Account savedAccount = accountRepository.save(testAccount);
        accountRepository.delete(savedAccount);

        Optional<Account> deletedAccount = accountRepository.findById(savedAccount.getId());
        assertThat(deletedAccount).isNotPresent();
    }

    @Test
    void testFindAllAccounts() {
        accountRepository.save(testAccount);
        List<Account> accounts = accountRepository.findAll();

        assertThat(accounts).isNotEmpty();
        assertThat(accounts.get(0).getUsername()).isEqualTo("john_doe");
    }
}
