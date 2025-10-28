package com.authSystem.Controller;



import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.authSystem.Dtos.UserDto;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Responses.SignUpResponse;
import com.authSystem.Service.UserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private UserService userService;

    // Create User
    @PostMapping("/users")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<SignUpResponse> createUser(@RequestBody UserDto dto) {
        SignUpResponse resp = userService.createUser(dto);
        return ResponseEntity.status(201).body(resp);
    }
    
    @PutMapping("/users/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<SignUpResponse> updateUser(@RequestBody UserDto dto, @PathVariable String id) {
        SignUpResponse resp = userService.updateUser(dto, id);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<MessageResponse> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        MessageResponse resp=new MessageResponse();
        resp.setMessage("User deleted successfully");
        resp.setStatus(HttpStatus.OK);
        resp.setSuccess(true);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/users/{id}/reset-password")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<SignUpResponse> resetPassword(@PathVariable String id) {
        SignUpResponse resp = userService.resetPassword(id);
        return ResponseEntity.ok(resp);
    }
    
    
    @GetMapping("/users/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<UserDto> getUserById(@PathVariable String id) {
        UserDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // ✅ Get all users
    @GetMapping("/users")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUser();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public ResponseEntity<UserDto> getCurrentUser() {
        UserDto userDto = userService.getCurrentLoggedInUser();
        return ResponseEntity.ok(userDto);
    }
    
    // ➕ Upload new image
    @PostMapping("/{userId}/upload-image")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public UserDto uploadImage(@PathVariable String userId, @RequestParam("file") MultipartFile file) throws IOException {
        return userService.uploadUserImage(userId, file);
    }

    // 🔄 Update existing image
    @PutMapping("/{userId}/update-image")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public UserDto updateImage(@PathVariable String userId, @RequestParam("file") MultipartFile file) throws IOException {
        return userService.updateUserImage(userId, file);
    }

    // ❌ Delete image
    @DeleteMapping("/{userId}/delete-image")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public ResponseEntity<MessageResponse> deleteImage(@PathVariable String userId) {
        userService.deleteUserImage(userId);
        MessageResponse resp=new MessageResponse();
        resp.setMessage("User deleted successfully");
        resp.setStatus(HttpStatus.OK);
        resp.setSuccess(true);
        return ResponseEntity.ok(resp);
    }


    
}
