package com.miniProjects.communityIssueReporter.config;

import com.miniProjects.communityIssueReporter.Services.CustomUserDetailService;
import com.miniProjects.communityIssueReporter.Services.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class securityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
    @Bean
    public AuthenticationProvider AuthenticationProvider(
            CustomUserDetailService UserDetailService,
            PasswordEncoder PasswordEncoder
    ){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(UserDetailService);
        provider.setPasswordEncoder(PasswordEncoder);
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity Http,
            AuthenticationProvider AuthenticationProvider,
            JwtService jwtService,
            CustomUserDetailService userDetailsService
    ) throws Exception {

        JwtAuthenticationFilter jwtAuthenticationFilter =
                new JwtAuthenticationFilter(
                        jwtService,
                        userDetailsService
                );

        Http
                .csrf(csrf -> csrf.disable())

                .authenticationProvider(AuthenticationProvider)

                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/register-admin"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/register-staff",
                                "/api/category"

                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/categories"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/issue/{id}",
                                "/api/category/{id}"
                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/category/{id}"
                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/issue/{id}/assign"
                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/issue"
                        ).hasRole("CITIZEN")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/users",
                                "/api/issues"
                        )
                        .hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/issue/{id}/status"
                        )
                        .hasRole("STAFF")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/staff/my-assigned-issues"
                        )
                        .hasRole("STAFF")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/citizen/my-issues"
                        ).hasRole("CITIZEN")
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/issue/{id}/comment"
                        ).hasAnyRole("STAFF","CITIZEN","ADMIN")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/issue/{id}/comments",
                                "/api/issue/{id}"
                        ).authenticated()
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return Http.build();
    }

}
