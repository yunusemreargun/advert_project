package com.example.advertproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                .requestMatchers("/login", "/").permitAll() // Login page and root are public
                .requestMatchers("/campaigns/**", "/customers/**", "/employees/**", "/payments/**").hasAnyRole("USER", "ADMIN") // These pages require USER or ADMIN role
                .anyRequest().authenticated() // Any other request requires authentication
            )
            .formLogin((form) -> form
                .loginPage("/login")
                .defaultSuccessUrl("/campaigns", true) // Redirect to campaigns after successful login
                .permitAll()
            )
            .logout((logout) -> logout
                .logoutSuccessUrl("/login?logout") // Redirect to login page with logout message
                .permitAll());

        return http.build();
    }



    @Bean
    public PasswordEncoder passwordEncoder() {
        // WARNING: This is not secure! For testing purposes only.
        return NoOpPasswordEncoder.getInstance();
    }
}

