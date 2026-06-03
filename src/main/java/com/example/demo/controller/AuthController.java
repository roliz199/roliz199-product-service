package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.LoginRequest;
import com.example.demo.models.LoginResponse;
import com.example.demo.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private JwtUtil jwtService;

	//@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Validated @RequestBody LoginRequest login) {
			String token = null;
			LoginResponse resp = new LoginResponse();
		// VALIDACIÓN SIMPLE
		if (login.getUser().equals("admin") && login.getPassword().equals("1234")) {
				token =jwtService.generarToken(login.getUser());
				resp.setToken(token);
				return ResponseEntity.ok(resp);
		}

	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
}
