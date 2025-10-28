package com.authSystem.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.UserDto;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Responses.SignUpResponse;

public interface UserService {
	
	public SignUpResponse createUser(UserDto dto);
	public SignUpResponse updateUser(UserDto dto,String id);
	public void deleteUser(String id);
	public SignUpResponse resetPassword(String id);
	
	public UserDto getUserById(String id);
	public List<UserDto> getAllUser();
	UserDto getCurrentLoggedInUser();
	
	  // Upload user image
    UserDto uploadUserImage(String userId, MultipartFile file) throws IOException;

    // Update user image
    UserDto updateUserImage(String userId, MultipartFile file) throws IOException;

    // Delete user image
    void deleteUserImage(String userId);



}
