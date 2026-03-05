package com.college.admission.controller;

import com.college.admission.dto.UserDTO;
import com.college.admission.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Integer id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/role/{roleName}")
    public List<UserDTO> getUsersByRole(@PathVariable String roleName) {
        return userService.getUsersByRole(roleName);
    }

    @PutMapping("/{userId}/role/{roleId}")
    public ResponseEntity<UserDTO> updateUserRole(
            @PathVariable Integer userId,
            @PathVariable Integer roleId) {
        return ResponseEntity.ok(userService.updateUserRole(userId, roleId));
    }

    @PutMapping("/{userId}/toggle-active")
    public ResponseEntity<UserDTO> toggleActive(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.toggleUserActive(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}