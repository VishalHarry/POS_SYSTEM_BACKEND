package com.authSystem.Exceptions;

public class RoleNotFoundException extends RuntimeException {
	   public RoleNotFoundException(String role) {
	        super("Role '" + role + "' not found");
	    }
}
