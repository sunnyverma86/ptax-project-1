package com.deloitte.util;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApiRequestLoggingFilter extends OncePerRequestFilter {

	private static final Logger logger = LogManager.getLogger(ApiRequestLoggingFilter.class);

	@Autowired
	private MeterRegistry meterRegistry;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		long startTime = System.currentTimeMillis();

		try {
			filterChain.doFilter(request, response);
		} finally {
			long duration = System.currentTimeMillis() - startTime;

			// Increment a counter for this endpoint
			meterRegistry.counter("api.requests", "endpoint", request.getRequestURI()).increment();

			// Log details using Log4j2
			logger.info("Request: {} {} | Status: {} | Duration: {} ms | Remote IP: {}", request.getMethod(),
					request.getRequestURI(), response.getStatus(), duration, request.getRemoteAddr());
		}
	}
}