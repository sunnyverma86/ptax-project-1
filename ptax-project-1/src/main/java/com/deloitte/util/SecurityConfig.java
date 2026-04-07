package com.deloitte.util; // or com.deloitte.util

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

	private final JwtUtil jwtUtil;

	public SecurityConfig(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder encoder) {
		InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
		manager.createUser(User.withUsername("admin").password(encoder.encode("admin123")).roles("USER").build());
		manager.createUser(User.withUsername("guest").password(encoder.encode("guest123")).roles("USER").build());
		return manager;
	}

	@Bean
	public UserDetailsService userDetailsService1(PasswordEncoder encoder) {
		var manager = new org.springframework.security.provisioning.InMemoryUserDetailsManager();
		manager.createUser(org.springframework.security.core.userdetails.User.withUsername("admin")
				.password(encoder.encode("admin123")).roles("USER").build());
		manager.createUser(org.springframework.security.core.userdetails.User.withUsername("guest")
				.password(encoder.encode("guest123")).roles("USER").build());
		return manager;
	}

	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter(UserDetailsService userDetailsService) {
		return new JwtAuthenticationFilter(jwtUtil, userDetailsService);
	}

	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		var authProvider = new org.springframework.security.authentication.dao.DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder);
		return authProvider;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
	}

	@Bean
	public org.springframework.security.web.SecurityFilterChain securityFilterChain(HttpSecurity http,
			JwtAuthenticationFilter jwtFilter) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(
				auth -> auth.requestMatchers("/api/auth/**").permitAll().requestMatchers("/api/**").authenticated())
				.sessionManagement(sess -> sess.sessionCreationPolicy(
						org.springframework.security.config.http.SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter,
						org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}