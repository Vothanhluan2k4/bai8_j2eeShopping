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
    public UserDetails loadUserByUsername(String username) {
        Account account = accountRepository.findByLoginName(username)
        .orElseThrow(() -> new UsernameNotFoundException("Could not find user"));
    Set<SimpleGrantedAuthority> authorities = account.getRoles().stream()
    .map(role > new SimpleGrantedAuthority(role.getName()))
    .collect(Collectors.toSet());
    return new org.springframework.security.core.userdetails.User(
    account.getLogin_name(),
    account.getPassword(),
    authorities
    );
    }

}
