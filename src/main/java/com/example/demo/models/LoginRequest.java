package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LoginRequest {
	
	
	@JsonProperty("USER")
    public String user;
	
	
	@JsonProperty("PASSWORD")
    public String password;
}
