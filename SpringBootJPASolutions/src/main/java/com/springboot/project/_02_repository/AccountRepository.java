package com.springboot.project._02_repository;

import com.springboot.project._01_model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
