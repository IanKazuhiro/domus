package com.domus.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
public class SecurityConfig {
	@Bean
	SecurityFilterChain filtroDeSeguranca(HttpSecurity http) throws Exception {
		return http
				.authorizeHttpRequests(regras -> regras
						.requestMatchers("/api/status").permitAll()
						.anyRequest().authenticated())
				.exceptionHandling(erros -> erros
						.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
				.build();
	}

}