package com.example.shopping.repository;

import java.lang.foreign.Linker.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.shopping.model.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    @Query("SELECT a FROM account a WHERE a.login_name = :login_name")
    Optional<Account> findByLoginName(String login_name);
    
}
