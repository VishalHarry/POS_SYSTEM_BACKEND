package com.authSystem.Responses;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class SignUpResponse {
	    private String id;
	    private String message;
	    private String name;
	    private String username;
	    private Set<String> roles;
}
