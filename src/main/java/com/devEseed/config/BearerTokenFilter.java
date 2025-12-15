package com.devEseed.config;

import org.springframework.stereotype.Component;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import com.devEseed.utils.TokenHolder;

@Component
public class BearerTokenFilter extends OncePerRequestFilter {

	@Autowired
	private TokenHolder tokenHolder;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
//		String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
//		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//			response.sendError(HttpStatus.UNAUTHORIZED.value(), "Missing or invalid Authorization header");
//			return;
//		}
//
//		String token = authHeader.substring(7);
//		String expected = tokenHolder.getToken();
//		if (expected == null || !expected.equals(token)) {
//			response.sendError(HttpStatus.UNAUTHORIZED.value(), "Invalid token");
//			return;
//		}
//		if (!tokenHolder.isValid(token)) {
//			response.sendError(HttpStatus.UNAUTHORIZED.value(), "Invalid or expired token");
//			return;
//		}

		filterChain.doFilter(request, response);

	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {

		String path = request.getRequestURI();
		// System.out.println("BearerTokenFilter applied to: " +
		// request.getRequestURI());

		String context = request.getContextPath(); // WAR name
		// System.out.println("ContextPath: " + request.getRequestURI());

		if (context != null && !context.isEmpty()) {
			path = path.substring(context.length());
		}

		return path.startsWith("/api/") || path.startsWith("/swagger-ui/") || path.startsWith("/v3/api-docs");
	}

}
