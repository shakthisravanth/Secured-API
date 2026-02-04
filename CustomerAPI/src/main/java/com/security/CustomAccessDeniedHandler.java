package com.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;

public class CustomAccessDeniedHandler
				implements AccessDeniedHandler {

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException ex) throws IOException {

		response.setStatus(403);
		response.setContentType("application/json");
		response.getWriter().write("{\"error\":\"Access Denied\",\"message\":\"You are not allowed to access this resource\"}");
	}
}