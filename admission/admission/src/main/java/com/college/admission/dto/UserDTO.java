// src/main/java/com/admission/dto/UserDTO.java
package com.college.admission.dto;

import lombok.Data;
import java.util.Set;

@Data
public class UserDTO {
    private Integer userID;
    private String username;
    private String email;
    private String fullName;
    private String roleName;
    private String roleDescription;
    private Integer studentID;
    private String studentName;
    private Integer officerID;
    private String officerName;
    private Boolean isActive;
    private Set<String> permissions;
    private String lastLogin;
    private String createdDate;
}