package com.job_portal.auth_service.config;

//public class SecurityConfig {
//}
//
//package com.jobportal.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/job-service/v3/api-docs",
                                "/auth-service/v3/api-docs"
                        ).permitAll() // login, register open
                        .anyRequest().authenticated() // rest secured
                );

        return http.build();
    }
}