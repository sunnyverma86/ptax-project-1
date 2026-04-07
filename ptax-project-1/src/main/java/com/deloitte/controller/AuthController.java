package com.deloitte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.util.JwtUtil;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.Data;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/api/auth")
@Log4j2
public class AuthController {

	@Autowired
	private MeterRegistry meterRegistry;

	private final AuthenticationManager authManager;
	private final JwtUtil jwtUtil;
	private final UserDetailsService userDetailsService;

	public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UserDetailsService userDetailsService) {
		this.authManager = authManager;
		this.jwtUtil = jwtUtil;
		this.userDetailsService = userDetailsService;
	}

	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request) {
		log.info("Login attempt for username: {}", request.getUsername());
		meterRegistry.counter("api.requests", "endpoint", "/api/auth/login").increment();

		try {
			// Authenticate user
			authManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

			// Load user details
			UserDetails user = userDetailsService.loadUserByUsername(request.getUsername());
			String token = jwtUtil.generateToken(user.getUsername());

			log.info("Login successful for username: {}", request.getUsername());
			return new AuthResponse(token);

		} catch (BadCredentialsException ex) {
			log.warn("Invalid login attempt for username: {}", request.getUsername());
			throw ex; // Let Spring handle response status 401
		} catch (Exception ex) {
			log.error("Unexpected error during login for username: {}", request.getUsername(), ex);
			throw ex;
		}
	}

	@Data
	static class AuthRequest {
		private String username;
		private String password; // Never log the password
	}

	@Data
	static class AuthResponse {
		private final String token;
	}
}