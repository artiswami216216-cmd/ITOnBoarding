package com.Tech.BordingSystem.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	    @Autowired
	    private CustomSuccessHandler customSuccessHandler;

	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/register","/login","/api/**","/css/**","/js/**", "/images/**"
	              ).permitAll()

	                .requestMatchers("/admin/**")
	                .hasRole("ADMIN")

	                .requestMatchers("/hr/**")
	                .hasRole("HR")

	                .requestMatchers("/manager/**")
	                .hasRole("MANAGER")

	                .requestMatchers("/employee/**")
	                .hasRole("EMPLOYEE")
	                
	                .requestMatchers("/admin-system/**")
	                .hasRole("ADMIN_SYSTEM")

	                .anyRequest().authenticated()
	            )

	            .formLogin(login -> login
	                .loginPage("/login")
	                .successHandler(customSuccessHandler)
	                .permitAll()
	            )

	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout")
	                .invalidateHttpSession(true)
	                .deleteCookies("JSESSIONID")
	                .permitAll()
	            );

	        return http.build();
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {

	        return new BCryptPasswordEncoder();
	    }
	}