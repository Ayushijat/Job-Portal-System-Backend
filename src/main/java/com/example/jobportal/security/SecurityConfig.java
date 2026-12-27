package com.example.jobportal.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception{
        http
                .csrf(csrf-> csrf.disable())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/api/auth/**")
                        .permitAll()
                        .requestMatchers("/api/job-seeker/**").hasRole("JOB_SEEKER")
                        .requestMatchers("/api/recruiter/**").hasRole("RECRUITER")
                        .requestMatchers(HttpMethod.GET,"/api/jobs/**").hasAnyRole("JOB_SEEKER","RECRUITER")
                        .requestMatchers(HttpMethod.POST,"/api/jobs/**").hasRole("RECRUITER")
                        .requestMatchers(HttpMethod.PUT,"/api/jobs/**").hasRole("RECRUITER")
                        .requestMatchers(HttpMethod.DELETE,"/api/jobs/**").hasRole("RECRUITER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/applications/jobs/**"
                        ).hasRole("JOB_SEEKER")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/applications/my"
                        ).hasRole("JOB_SEEKER")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/applications/recruiter"
                        ).hasRole("RECRUITER")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/applications/*/status"
                        ).hasRole("RECRUITER")

                        .requestMatchers("/api/saved-jobs/**")
                        .hasRole("JOB_SEEKER")


                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        .anyRequest().authenticated()

                )
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );
        return http.build();
    }
}
