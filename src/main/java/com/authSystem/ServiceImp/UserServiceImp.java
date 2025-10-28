package com.authSystem.ServiceImp;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.UserDto;
import com.authSystem.Entity.Role;
import com.authSystem.Entity.User;
import com.authSystem.Exceptions.RoleNotFoundException;
import com.authSystem.Exceptions.UserAlreadyExistsException;
import com.authSystem.Responses.SignUpResponse;
import com.authSystem.Service.UserService;
import com.authSystem.repos.RoleRepo;
import com.authSystem.repos.UserRepo;
@Service
public class UserServiceImp  implements UserService{
	
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ImageUploadService imageUploadService;

    @Override
    public SignUpResponse createUser(UserDto dto) {
        // 1️⃣ Check duplicate username
        if (userRepo.findByUserName(dto.getUserName()).isPresent()) {
            throw new UserAlreadyExistsException(dto.getUserName());
        }

        // 2️⃣ Fetch or create roles
        Set<Role> roles = dto.getRoles().stream()
                .map(roleName -> roleRepo.findByName(roleName)
                        .orElseGet(() -> {
                            Role newRole = new Role();
                            newRole.setName(roleName);
                            return roleRepo.save(newRole);
                        }))
                .collect(Collectors.toSet());

        // 3️⃣ Create User
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setName(dto.getName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRoles(roles);

        userRepo.save(user);

        // 4️⃣ Prepare Response
        SignUpResponse resp = new SignUpResponse();
        resp.setMessage("User created successfully by admin");
        resp.setId(user.getUserId());
        resp.setName(user.getName());
        resp.setUsername(user.getUserName());
        resp.setRoles(roles.stream().map(Role::getName).collect(Collectors.toSet()));

        return resp;
    }


    @Override
    public SignUpResponse updateUser(UserDto dto, String id) {
        User user = userRepo.findById(id).orElseThrow(() -> new UsernameNotFoundException(id));

        if (dto.getName() != null) user.setName(dto.getName());
        if (dto.getPassword() != null) user.setPassword(passwordEncoder.encode(dto.getPassword()));

        if (dto.getRoles() != null && !dto.getRoles().isEmpty()) {
            Set<Role> roles = dto.getRoles().stream()
                    .map(roleName -> roleRepo.findByName(roleName)
                            .orElseThrow(() -> new RoleNotFoundException(roleName)))
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        }

        userRepo.save(user);

        SignUpResponse resp = new SignUpResponse();
        resp.setMessage("User updated successfully");
        resp.setId(user.getUserId());
        resp.setName(user.getName());
        resp.setUsername(user.getUserName());
        resp.setRoles(user.getRoles().stream().map(Role::getName).collect(Collectors.toSet()));

        return resp;
    }

    @Override
    public void deleteUser(String id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException(id));

        // 1️⃣ Delete user's image from Cloudinary if exists
        if (user.getImageUrl() != null && !user.getImageUrl().isEmpty()) {
            String publicId = imageUploadService.extractPublicId(user.getImageUrl());
            try {
                imageUploadService.deleteFile(publicId);
            } catch (Exception e) {
                System.err.println("Failed to delete user image from Cloudinary: " + e.getMessage());
            }
        }

        // 2️⃣ Delete user from DB
        userRepo.delete(user); // Hard delete
        // Optional: Soft delete -> set active=false instead of deleting
    }


    @Override
    public UserDto getUserById(String id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));

        // Map User entity to UserDto
      return modelMapper.map(user, UserDto.class);

        
    }

    @Override
    public List<UserDto> getAllUser() {
        List<User> users = userRepo.findAll();

        // Filter out admin user(s)
        List<UserDto> userDtos = users.stream()
                .filter(user -> !user.getRoles().stream()
                                      .anyMatch(role -> role.getName().equalsIgnoreCase("ADMIN")))
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();

        return userDtos;
    }
    
    @Override
    public UserDto getCurrentLoggedInUser() {
        // Get the currently authenticated username from Spring Security context
        String currentUsername = org.springframework.security.core.context.SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // Fetch user from database
        User user = userRepo.findByUserName(currentUsername)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + currentUsername));

        // Convert entity to DTO
        return modelMapper.map(user, UserDto.class);
    }
    
    

    // Upload new image
    @Override
    public UserDto uploadUserImage(String userId, MultipartFile file) throws IOException {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getImageUrl() != null) {
            throw new RuntimeException("User already has an image. Use update to replace it.");
        }

        String imageUrl = imageUploadService.imageUploadService(file);
        user.setImageUrl(imageUrl);
        User savedUser= userRepo.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    // Update existing image
    @Override
    public UserDto updateUserImage(String userId, MultipartFile file) throws IOException {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Delete old image from Cloudinary if exists
        if (user.getImageUrl() != null && !user.getImageUrl().isEmpty()) {
            String publicId = imageUploadService.extractPublicId(user.getImageUrl());
            try {
                imageUploadService.deleteFile(publicId);
            } catch (Exception e) {
                System.err.println("Failed to delete old image: " + e.getMessage());
            }
        }

        // Upload new image
        String newImageUrl = imageUploadService.imageUploadService(file);
        user.setImageUrl(newImageUrl);
        User savedUser=  userRepo.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    // Delete image
    @Override
    public void deleteUserImage(String userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getImageUrl() != null && !user.getImageUrl().isEmpty()) {
            String publicId = imageUploadService.extractPublicId(user.getImageUrl());
            try {
                imageUploadService.deleteFile(publicId);
            } catch (Exception e) {
                System.err.println("Failed to delete image from Cloudinary: " + e.getMessage());
            }
        }

        user.setImageUrl(null);
        userRepo.save(user);
    }


	@Override
	public SignUpResponse resetPassword(String id) {
		// TODO Auto-generated method stub
		return null;
	}



}
