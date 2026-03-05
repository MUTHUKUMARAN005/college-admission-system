// src/main/java/com/admission/dto/LoginRequest.java
package com.college.admission.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}