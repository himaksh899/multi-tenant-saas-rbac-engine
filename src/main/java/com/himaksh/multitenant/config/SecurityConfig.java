package com.himaksh.multitenant.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // This is my settings file, whatever it has just save it.
@EnableWebSecurity // Security rules will be mine
public class SecurityConfig {

    @Bean // Bean says "Make this thing and keep it to yourself and give to whoever needed"
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(); // Inside is not passwordEncoder so in future if we want to change also, we can simply do one change here.
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
            // Disable CSRF protection.
            // Generally appropriate for stateless APIs using JWT in the Authorization header.
            .csrf(csrf -> csrf.disable())

            // Define access rules for incoming HTTP requests
            .authorizeHttpRequests(auth -> auth

                // Allow public access to all authentication APIs
                // Example: register-tenant, login
                .requestMatchers("/api/auth/**").permitAll()

                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                // Require authentication for every other API endpoint
                .anyRequest().authenticated()
            )
            // Enable HTTP Basic username-password authentication
            // Currently used for testing protected endpoints
            .httpBasic(httpBasic -> {});

        // Build the configured security filter chain and return it to Spring
        return http.build();
            
    }
    
}
