package com.college.admission.service;

import com.college.admission.dto.UserDTO;
import com.college.admission.model.Permission;
import com.college.admission.model.Role;
import com.college.admission.model.User;
import com.college.admission.repository.RoleRepository;
import com.college.admission.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<UserDTO> getUserById(Integer id) {
        return userRepository.findById(id).map(this::convertToDTO);
    }

    public List<UserDTO> getUsersByRole(String roleName) {
        return userRepository.findByRoleRoleName(roleName).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserDTO updateUserRole(Integer userId, Integer roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);
        userRepository.save(user);
        return convertToDTO(user);
    }

    public UserDTO toggleUserActive(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsActive(!user.getIsActive());
        userRepository.save(user);
        return convertToDTO(user);
    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserID(user.getUserID());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setRoleName(user.getRole().getRoleName());
        dto.setRoleDescription(user.getRole().getDescription());
        dto.setStudentID(user.getStudent() != null ? user.getStudent().getStudentID() : null);
        dto.setStudentName(user.getStudent() != null ? user.getStudent().getName() : null);
        dto.setOfficerID(user.getOfficer() != null ? user.getOfficer().getOfficerID() : null);
        dto.setOfficerName(user.getOfficer() != null ? user.getOfficer().getName() : null);
        dto.setIsActive(user.getIsActive());
        dto.setPermissions(user.getRole().getPermissions().stream()
                .map(Permission::getPermissionName)
                .collect(java.util.stream.Collectors.toSet()));
        dto.setLastLogin(user.getLastLogin() != null ? user.getLastLogin().toString() : null);
        dto.setCreatedDate(user.getCreatedDate() != null ? user.getCreatedDate().toString() : null);
        return dto;
    }
}