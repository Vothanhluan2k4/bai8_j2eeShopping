package com.example.shopping.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.web.SecurityFilterChain;

import com.example.shopping.service.AccountService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AccountService accountService;

    public PasswordEncoder


    // @Bean
    // public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
    //     UserDetails user = User.withUsername("user").password(passwordEncoder.encode("123456")).build();
    //     UserDetails admin = User.withUsername("admin").password(passwordEncoder.encode("admin123")).build();

    //     return new InMemoryUserDetailsManager(user, admin );
    // }

    // @Bean
    // public PasswordEncoder passwordEncoder(){
    //     return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    // }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
    //     http.authorizeHttpRequests(authorize -> authorize
    //         .requestMatchers( "/product/create" , "/product/edit" , "/product/delete").hasRole("ADMIN")
    //         .requestMatchers("/products").hasAnyRole("USER", "ADMIN")
    //         .anyRequest().authenticated()
    //     )
    //     .formLogin(Customizer.withDefaults());
    //     return http.build();
    // }

}
