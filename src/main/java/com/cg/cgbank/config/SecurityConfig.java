/*
package com.cg.cgbank.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                       .requestMatchers("/products/name/**").permitAll()
                        */
/* employee end points
                         * *//*

                        .requestMatchers("/api/v1/employees/**").permitAll()
                        .requestMatchers("/products/rewards/**").authenticated()

                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());

        return http.build();


    }
}
*/
