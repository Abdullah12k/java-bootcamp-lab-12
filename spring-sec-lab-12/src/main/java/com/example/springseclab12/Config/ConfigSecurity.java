package com.example.springseclab12.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class ConfigSecurity {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/auth/register")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/v1/blog/get",
                                "/api/v1/blog/my-blogs",
                                "/api/v1/blog/get/**",
                                "/api/v1/blog/title/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/blog/add")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/v1/blog/update/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/v1/blog/delete/**")
                        .authenticated()

                        .anyRequest()
                        .denyAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )

                .httpBasic(httpBasic -> {});

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}