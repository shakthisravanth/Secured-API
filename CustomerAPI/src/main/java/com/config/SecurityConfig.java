package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

        @Bean
        public InMemoryUserDetailsManager userDetailsService() {

                UserDetails user =
                                User.withDefaultPasswordEncoder()
                                                .username("user")
                                                .password("1234")
                                                .roles("USER")
                                                .build();

                UserDetails admin =
                                User.withDefaultPasswordEncoder()
                                                .username("admin")
                                                .password("1234")
                                                .roles("ADMIN")
                                                .build();

                UserDetails test =
                                User.withDefaultPasswordEncoder()
                                                .username("test")
                                                .password("test")
                                                .roles("TEST")
                                                .build();

                //return new InMemoryUserDetailsManager(user, admin);
                return new InMemoryUserDetailsManager(user, admin, test);
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http)throws Exception {
                http .csrf().disable().authorizeHttpRequests(auth -> auth 
                                        .requestMatchers("/customers").hasAnyRole("USER","ADMIN")
                                        .requestMatchers("/customers/*").hasRole("ADMIN")
                                        .anyRequest().authenticated()
                                        ).httpBasic();

                        return http.build();
        }
}