// src/main/java/com/admission/dto/RegisterRequest.java
package com.college.admission.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String roleName;
    private Integer studentID;
    private Integer officerID;
}