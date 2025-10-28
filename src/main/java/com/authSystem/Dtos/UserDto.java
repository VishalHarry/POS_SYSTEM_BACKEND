package com.authSystem.Dtos;


import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private String id;
	private String name;
	private String userName;
	private String password;
    private String imageUrl;
	 private Set<String> roles;

}
