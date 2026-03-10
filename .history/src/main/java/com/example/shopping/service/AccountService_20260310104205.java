package com.example.shopping.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.shopping.repository.AccountRepository;

public class AccountService implements UserDetailsService{
    @Auto
    private AccountRepository accountRepository;

}
