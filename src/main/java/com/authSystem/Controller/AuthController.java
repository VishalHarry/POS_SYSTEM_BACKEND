package com.authSystem.Controller;

import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authSystem.Dtos.LoginDto;
import com.authSystem.Dtos.UserDto;
import com.authSystem.Entity.Role;
import com.authSystem.Entity.User;
import com.authSystem.Exceptions.RoleNotFoundException;
import com.authSystem.Exceptions.UserAlreadyExistsException;
import com.authSystem.Responses.LoginResponse;
import com.authSystem.Responses.MessageResponse;
import com.authSystem.Responses.SignUpResponse;
import com.authSystem.Security.JwtProvider;
import com.authSystem.Security.TokenBlacklistService;
import com.authSystem.repos.RoleRepo;
import com.authSystem.repos.UserRepo;

import io.jsonwebtoken.JwtParser;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtProvider jwtProvider;

    @Autowired
    private AuthenticationManager authManager; // ✅ add this
    

    @Autowired
    private TokenBlacklistService tokenBlacklistService;


    @PostMapping("/signup")
    public ResponseEntity<SignUpResponse> signup(@RequestBody UserDto dto) {

        // 1️⃣ Check duplicate username
        if (userRepo.findByUserName(dto.getUserName()).isPresent()) {
            throw new UserAlreadyExistsException(dto.getUserName());
        }

        // 2️⃣ Determine roles (default USER if none provided)
        Set<String> roleNames = dto.getRoles();
        if (roleNames == null || roleNames.isEmpty()) {
            roleNames = Set.of("USER");
        }

        // 3️⃣ Fetch or create roles
        Set<Role> roles = roleNames.stream()
                .map(roleName -> roleRepo.findByName(roleName).orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName(roleName);
                    return roleRepo.save(newRole);
                }))
                .collect(Collectors.toSet());

        // 4️⃣ Create user
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setName(dto.getName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRoles(roles);

        userRepo.save(user);

        // 5️⃣ Prepare response
        Set<String> savedRoles = roles.stream().map(Role::getName).collect(Collectors.toSet());
        SignUpResponse response = new SignUpResponse();
        response.setMessage("User Registered Successfully!!");
        response.setUsername(user.getUserName());
        response.setName(user.getName());
        response.setRoles(savedRoles);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

 
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginDto dto) {

        // 1️⃣ Authenticate
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUserName(), dto.getPassword())
        );

        // 2️⃣ Fetch user
        User user = userRepo.findByUserName(dto.getUserName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3️⃣ Generate JWT token
        String token = jwtProvider.generateToken(auth);

        // 4️⃣ Prepare response
        Set<String> roles = user.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
        LoginResponse response = new LoginResponse();
        response.setMessage("Login Successful");
        response.setUsername(user.getUserName());
        response.setRoles(roles);
        response.setToken(token);

        return ResponseEntity.ok(response);
    }
    
    

    @PostMapping("/logout")
    public ResponseEntity<MessageResponse> logout(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        tokenBlacklistService.blacklistToken(token);
        MessageResponse resp=new MessageResponse();
        resp.setMessage("Logout successful");
        resp.setSuccess(true);
        resp.setStatus(HttpStatus.OK);
        return ResponseEntity.ok(resp);
    }
}
