package com.CounterX.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // Public Pages
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/cart.html",
                                "/order.html",
                                "/bill.html",
                                "/payment.html",

                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()

                        // Admin Authentication
                        .requestMatchers(
                                "/admin/login",
                                "/admin/register"
                        ).permitAll()

                        // Swagger
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // Customer Menu APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/menu/**"
                        ).permitAll()

                        // Customer APIs
                        .requestMatchers("/orders/**")
                        .permitAll()

                        .requestMatchers("/order-items/**")
                        .permitAll()

                        .requestMatchers("/bills/**")
                        .permitAll()

                        .requestMatchers("/payments/**")
                        .permitAll()

                        .requestMatchers("/cart/**")
                        .permitAll()

                        // Remaining APIs require JWT
                        .anyRequest()
                        .authenticated()

                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }
}