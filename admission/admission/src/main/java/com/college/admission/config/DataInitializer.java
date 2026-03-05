package com.college.admission.config;

import com.college.admission.model.Permission;
import com.college.admission.model.Role;
import com.college.admission.repository.PermissionRepository;
import com.college.admission.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public DataInitializer(RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    public void run(String... args) {
        Map<String, Permission> permissionsByName = ensurePermissions();

        Role studentRole = ensureRoleExists("STUDENT", "Student role");
        Role viewerRole = ensureRoleExists("VIEWER", "Viewer role");

        // Only attach defaults when a role has no permissions yet.
        ensureRolePermissions(studentRole, permissionsByName, Set.of(
                "DASHBOARD_VIEW",
                "STUDENT_VIEW",
                "APPLICATION_VIEW",
                "APPLICATION_CREATE",
                "APPLICATION_EDIT",
                "COLLEGE_VIEW",
                "COURSE_VIEW",
                "DEPARTMENT_VIEW",
                "PAYMENT_VIEW",
                "PAYMENT_CREATE",
                "NOTIFICATION_VIEW",
                "DOCUMENT_VIEW",
                "DOCUMENT_CREATE",
                "RECORD_VIEW"
        ));
        ensureRolePermissions(viewerRole, permissionsByName, Set.of(
                "DASHBOARD_VIEW",
                "STUDENT_VIEW",
                "APPLICATION_VIEW",
                "COLLEGE_VIEW",
                "COURSE_VIEW",
                "DEPARTMENT_VIEW",
                "PAYMENT_VIEW",
                "NOTIFICATION_VIEW",
                "DOCUMENT_VIEW",
                "OFFICER_VIEW",
                "RECORD_VIEW"
        ));
    }

    private Map<String, Permission> ensurePermissions() {
        Map<String, String[]> permissionSeeds = new LinkedHashMap<>();
        permissionSeeds.put("STUDENT_VIEW", new String[]{"Student", "View students"});
        permissionSeeds.put("STUDENT_CREATE", new String[]{"Student", "Create students"});
        permissionSeeds.put("STUDENT_EDIT", new String[]{"Student", "Edit students"});
        permissionSeeds.put("STUDENT_DELETE", new String[]{"Student", "Delete students"});

        permissionSeeds.put("APPLICATION_VIEW", new String[]{"Application", "View applications"});
        permissionSeeds.put("APPLICATION_CREATE", new String[]{"Application", "Create applications"});
        permissionSeeds.put("APPLICATION_EDIT", new String[]{"Application", "Edit applications"});
        permissionSeeds.put("APPLICATION_DELETE", new String[]{"Application", "Delete applications"});
        permissionSeeds.put("APPLICATION_APPROVE", new String[]{"Application", "Approve applications"});

        permissionSeeds.put("COLLEGE_VIEW", new String[]{"College", "View colleges"});
        permissionSeeds.put("COLLEGE_CREATE", new String[]{"College", "Create colleges"});
        permissionSeeds.put("COLLEGE_EDIT", new String[]{"College", "Edit colleges"});
        permissionSeeds.put("COLLEGE_DELETE", new String[]{"College", "Delete colleges"});

        permissionSeeds.put("DEPARTMENT_VIEW", new String[]{"Department", "View departments"});
        permissionSeeds.put("DEPARTMENT_CREATE", new String[]{"Department", "Create departments"});
        permissionSeeds.put("DEPARTMENT_EDIT", new String[]{"Department", "Edit departments"});
        permissionSeeds.put("DEPARTMENT_DELETE", new String[]{"Department", "Delete departments"});

        permissionSeeds.put("COURSE_VIEW", new String[]{"Course", "View courses"});
        permissionSeeds.put("COURSE_CREATE", new String[]{"Course", "Create courses"});
        permissionSeeds.put("COURSE_EDIT", new String[]{"Course", "Edit courses"});
        permissionSeeds.put("COURSE_DELETE", new String[]{"Course", "Delete courses"});

        permissionSeeds.put("PAYMENT_VIEW", new String[]{"Payment", "View payments"});
        permissionSeeds.put("PAYMENT_CREATE", new String[]{"Payment", "Create payments"});
        permissionSeeds.put("PAYMENT_DELETE", new String[]{"Payment", "Delete payments"});

        permissionSeeds.put("NOTIFICATION_VIEW", new String[]{"Notification", "View notifications"});
        permissionSeeds.put("NOTIFICATION_CREATE", new String[]{"Notification", "Create notifications"});
        permissionSeeds.put("NOTIFICATION_DELETE", new String[]{"Notification", "Delete notifications"});

        permissionSeeds.put("DOCUMENT_VIEW", new String[]{"Document", "View documents"});
        permissionSeeds.put("DOCUMENT_CREATE", new String[]{"Document", "Create documents"});
        permissionSeeds.put("DOCUMENT_DELETE", new String[]{"Document", "Delete documents"});

        permissionSeeds.put("OFFICER_VIEW", new String[]{"Officer", "View officers"});
        permissionSeeds.put("OFFICER_CREATE", new String[]{"Officer", "Create officers"});
        permissionSeeds.put("OFFICER_EDIT", new String[]{"Officer", "Edit officers"});
        permissionSeeds.put("OFFICER_DELETE", new String[]{"Officer", "Delete officers"});

        permissionSeeds.put("RECORD_VIEW", new String[]{"Record", "View academic records"});
        permissionSeeds.put("RECORD_CREATE", new String[]{"Record", "Create academic records"});
        permissionSeeds.put("RECORD_DELETE", new String[]{"Record", "Delete academic records"});

        permissionSeeds.put("DASHBOARD_VIEW", new String[]{"Dashboard", "View dashboard"});
        permissionSeeds.put("DASHBOARD_STATS", new String[]{"Dashboard", "View dashboard stats"});

        permissionSeeds.put("USER_MANAGE", new String[]{"Administration", "Manage users"});
        permissionSeeds.put("ROLE_MANAGE", new String[]{"Administration", "Manage roles and permissions"});

        Map<String, Permission> result = new LinkedHashMap<>();
        for (Map.Entry<String, String[]> entry : permissionSeeds.entrySet()) {
            String permissionName = entry.getKey();
            String module = entry.getValue()[0];
            String description = entry.getValue()[1];

            Permission permission = permissionRepository.findByPermissionName(permissionName)
                    .orElseGet(() -> {
                        Permission created = new Permission();
                        created.setPermissionName(permissionName);
                        created.setModule(module);
                        created.setDescription(description);
                        return permissionRepository.save(created);
                    });
            result.put(permissionName, permission);
        }
        return result;
    }

    private Role ensureRoleExists(String roleName, String description) {
        Optional<Role> existing = roleRepository.findByRoleName(roleName);
        if (existing.isPresent()) {
            return existing.get();
        }

        Role role = new Role();
        role.setRoleName(roleName);
        role.setDescription(description);
        role.setCreatedDate(LocalDateTime.now());
        return roleRepository.save(role);
    }

    private void ensureRolePermissions(Role role, Map<String, Permission> permissionsByName, Set<String> permissionNames) {
        if (role.getPermissions() != null && !role.getPermissions().isEmpty()) {
            return;
        }

        Set<Permission> defaults = new HashSet<>();
        for (String permissionName : permissionNames) {
            Permission permission = permissionsByName.get(permissionName);
            if (permission != null) {
                defaults.add(permission);
            }
        }

        role.setPermissions(defaults);
        roleRepository.save(role);
    }
}
