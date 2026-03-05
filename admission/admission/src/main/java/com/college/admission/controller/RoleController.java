package com.college.admission.controller;


import com.college.admission.model.Permission;
import com.college.admission.model.Role;
import com.college.admission.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Integer id) {
        return roleService.getRoleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Role createRole(@RequestBody Role role) {
        return roleService.createRole(role);
    }

    @PutMapping("/{roleId}/permissions")
    public ResponseEntity<Role> updatePermissions(
            @PathVariable Integer roleId,
            @RequestBody Set<Integer> permissionIds) {
        return ResponseEntity.ok(roleService.updateRolePermissions(roleId, permissionIds));
    }

    @GetMapping("/permissions")
    public List<Permission> getAllPermissions() {
        return roleService.getAllPermissions();
    }

    @GetMapping("/permissions/module/{module}")
    public List<Permission> getPermissionsByModule(@PathVariable String module) {
        return roleService.getPermissionsByModule(module);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}