package com.Tech.BordingSystem.config;

import java.io.IOException;
import java.util.Collection;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler{
	
	@Override
	public void onAuthenticationSuccess(
			HttpServletRequest request, 
			HttpServletResponse response,
			Authentication authentication)
		    throws IOException, ServletException {
		
		Collection<? extends GrantedAuthority>authorities
		=authentication.getAuthorities();
		
		for(GrantedAuthority authority : authorities) {
			String role = authority.getAuthority();
			
			if(role.equals("ROLE_ADMIN")) {
				response.sendRedirect("/admin/dashboard");
				return;
			}
			else if(role.equals("ROLE_HR")) {
				response.sendRedirect("/hr/profile");
				return;
			}
			else if(role.equals("ROLE_MANAGER")) {
				response.sendRedirect("/manager/dashboard");
				return;
			}
			else if(role.equals("ROLE_EMPLOYEE")) {
				response.sendRedirect("/employee/dashboard");
				return;
			}
			else if(role.equals("ROLE_ADMIN_SYSTEM")) {
				response.sendRedirect("/admin-system/dashboard");
				return;
			}
	}
		 response.sendRedirect("/login");
}
}