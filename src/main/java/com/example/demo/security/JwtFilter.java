package com.example.demo.security;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import com.example.demo.exception.handler.GlobalExceptionHandler;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class JwtFilter extends OncePerRequestFilter {

	private final GlobalExceptionHandler globalExceptionHandler;

	@Autowired
	private JwtUtil jwtService;

	JwtFilter(GlobalExceptionHandler globalExceptionHandler) {
		this.globalExceptionHandler = globalExceptionHandler;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (request.getRequestURI().startsWith("/auth/")) {			
		    filterChain.doFilter(request, response);
		    return;
		}		
		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {

			String token = authHeader.substring(7);			
			try {

				String user = jwtService.validarToken(token);

				UsernamePasswordAuthenticationToken authentication = new 
						UsernamePasswordAuthenticationToken(
								user, 
								null,
								List.of(new SimpleGrantedAuthority("ROLE_USER")));
				
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContextHolder.getContext().setAuthentication(authentication);
				log.info("USUARIO AUTENTICADO");
			} catch (Exception e) {				
				response.setStatus(401);
				response.setContentType("application/json");
				response.getWriter().write(
					    "{\"error\":\"Token inválido o expirado\",\"message\":\"" 
					    + e.getMessage() + "\"}"
					);
				log.error("ERROR EN LA AUTENTICACION");
				return;
			}
		}

		filterChain.doFilter(request, response);
	}
}