package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.security.CameraSecurityFilter;

@Configuration
public class SecurityConfig {

    private final CameraSecurityFilter cameraSecurityFilter;

    public SecurityConfig(CameraSecurityFilter cameraSecurityFilter) {
        this.cameraSecurityFilter = cameraSecurityFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .addFilterBefore(cameraSecurityFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}