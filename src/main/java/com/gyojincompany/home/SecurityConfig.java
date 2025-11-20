package com.gyojincompany.home;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/", "/login**", "/css/**").permitAll()
	            .anyRequest().authenticated()
	        )
	        .oauth2Login(oauth -> oauth
	            .loginPage("/")
	            .defaultSuccessUrl("/home", true) // ★ 로그인 성공 후 무조건 /home 이동
	        )
	        .logout(logout -> logout.logoutSuccessUrl("/").permitAll());

	    return http.build();
	}

}

