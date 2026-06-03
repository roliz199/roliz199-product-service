package com.example.demo.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import lombok.extern.slf4j.Slf4j;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class JwtUtil {

	@Value("${jwt.secret}")
	private String SECRET;

	    public String generarToken(String username) {
	    	String token =JWT.create()
	                .withSubject(username)
	                .withIssuedAt(new Date())
	                //.withExpiresAt(new Date(System.currentTimeMillis() + 86400000)) UN DIA
	                .withExpiresAt(new Date(System.currentTimeMillis() + 60000)) //UN MINUTO
	                .sign(Algorithm.HMAC256(SECRET));
	        log.info("TOKEN GENERADO: {}", token);
	    	return token;	        	      
	    }

	    public String validarToken(String token) {
	    		log.info("VALIDA TOKEN");
	        return JWT.require(Algorithm.HMAC256(SECRET))
	                .build()
	                .verify(token)
	                .getSubject();
	    }
}