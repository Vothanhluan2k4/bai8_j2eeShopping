package com.example.shopping.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.shopping.model.Account;
import com.example.shopping.repository.AccountRepository;

public class AccountService implements UserDetailsService{
    @Autowired
    private AccountRepository accountRepository;

    @Override
   

}
