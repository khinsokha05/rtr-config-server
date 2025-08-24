package com.sokha.configserver;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain configureFilterChain(HttpSecurity http) throws Exception {

        // All endpoints are secured
        http.authorizeHttpRequests(endpoints -> endpoints
                .requestMatchers("/monitor/**").permitAll()
                .anyRequest()
                .authenticated()
        );

        http.formLogin(AbstractHttpConfigurer::disable);
        // Config security mechanism -> HTTP BASIC AUTH
        // Use Authorization header
        http.httpBasic(Customizer.withDefaults());
        // Disable CSRF token
        http.csrf(AbstractHttpConfigurer::disable);

        http.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        return http.build();
    }

}
