package com.college.admission.service;

// src/main/java/com/admission/service/RoleService.jav
import com.college.admission.model.Permission;
import com.college.admission.model.Role;
import com.college.admission.repository.PermissionRepository;
import com.college.admission.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Optional<Role> getRoleById(Integer id) {
        return roleRepository.findById(id);
    }

    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByRoleName(name);
    }

    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    public Role updateRolePermissions(Integer roleId, Set<Integer> permissionIds) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        Set<Permission> permissions = new java.util.HashSet<>(
                permissionRepository.findAllById(permissionIds)
        );
        role.setPermissions(permissions);
        return roleRepository.save(role);
    }

    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();
    }

    public List<Permission> getPermissionsByModule(String module) {
        return permissionRepository.findByModule(module);
    }

    public void deleteRole(Integer id) {
        roleRepository.deleteById(id);
    }
}