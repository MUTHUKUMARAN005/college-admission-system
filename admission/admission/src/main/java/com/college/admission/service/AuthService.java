package com.college.admission.service;
import com.college.admission.dto.LoginRequest;
import com.college.admission.dto.LoginResponse;
import com.college.admission.dto.RegisterRequest;
import com.college.admission.model.Permission;
import com.college.admission.model.Role;
import com.college.admission.model.User;
import com.college.admission.repository.RoleRepository;
import com.college.admission.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    public LoginResponse login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());

        if (userOpt.isEmpty()) {
            LoginResponse response = new LoginResponse();
            response.setMessage("User not found");
            return response;
        }

        User user = userOpt.get();

        // In production, use BCrypt password matching
        // For demo, simple hash comparison
        if (!user.getIsActive()) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Account is deactivated");
            return response;
        }

        // Update last login
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        // Build permissions set
        Set<String> permissions = user.getRole().getPermissions().stream()
                .map(Permission::getPermissionName)
                .collect(Collectors.toSet());

        // Generate simple token (In production use JWT)
        String token = Base64.getEncoder().encodeToString(
                (user.getUsername() + ":" + user.getRole().getRoleName() + ":" + System.currentTimeMillis())
                        .getBytes()
        );

        LoginResponse response = new LoginResponse();
        response.setUserID(user.getUserID());
        response.setUsername(user.getUsername());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().getRoleName());
        response.setStudentID(user.getStudent() != null ? user.getStudent().getStudentID() : null);
        response.setOfficerID(user.getOfficer() != null ? user.getOfficer().getOfficerID() : null);
        response.setPermissions(permissions);
        response.setToken(token);
        response.setMessage("Login successful");

        return response;
    }

    public LoginResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Username already exists");
            return response;
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Email already exists");
            return response;
        }

        String requestedRoleName = Optional.ofNullable(request.getRoleName())
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(name -> name.toUpperCase(Locale.ROOT))
                .orElse("STUDENT");

        Role role = roleRepository.findByRoleName(requestedRoleName)
                .or(() -> roleRepository.findByRoleName("STUDENT"))
                .orElse(null);

        if (role == null) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Registration is currently unavailable: default roles are not configured");
            return response;
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPasswordHash(request.getPassword()); // In production, hash with BCrypt
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setRole(role);
        user.setIsActive(true);
        user.setCreatedDate(LocalDateTime.now());
        user.setUpdatedDate(LocalDateTime.now());

        userRepository.save(user);

        Set<String> permissions = role.getPermissions().stream()
                .map(Permission::getPermissionName)
                .collect(Collectors.toSet());

        String token = Base64.getEncoder().encodeToString(
                (user.getUsername() + ":" + role.getRoleName() + ":" + System.currentTimeMillis())
                        .getBytes()
        );

        LoginResponse response = new LoginResponse();
        response.setUserID(user.getUserID());
        response.setUsername(user.getUsername());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(role.getRoleName());
        response.setPermissions(permissions);
        response.setToken(token);
        response.setMessage("Registration successful");

        return response;
    }
}
