// src/main/java/com/admission/dto/LoginResponse.java
package com.college.admission.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private Integer userID;
    private String username;
    private String fullName;
    private String email;
    private String role;
    private Integer studentID;
    private Integer officerID;
    private Set<String> permissions;
    private String token;
    private String message;
}