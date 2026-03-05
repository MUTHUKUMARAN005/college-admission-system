package com.college.admission.model;
// src/main/java/com/admission/model/Permission.java


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Permission")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer permissionID;

    @Column(nullable = false, unique = true)
    private String permissionName;

    @Column(nullable = false)
    private String module;

    private String description;
}