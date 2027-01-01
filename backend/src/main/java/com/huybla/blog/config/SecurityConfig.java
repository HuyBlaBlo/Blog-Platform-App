package com.huybla.blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // 1. Bắt buộc tắt để Postman gửi POST không bị chặn
        .authorizeHttpRequests(auth -> auth
            .anyRequest().permitAll() // 2. Mở tạm tất cả các method (GET, POST, PUT, DELETE)
        );
    return http.build();
  }
}
