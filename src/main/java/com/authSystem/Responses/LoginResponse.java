package com.authSystem.Responses;

import java.util.Set;

import lombok.Data;
@Data
public class LoginResponse {
	private String message;
    private String username;
    private Set<String> roles;
    private String token;
}
