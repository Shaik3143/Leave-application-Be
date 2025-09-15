package com.example.leave_app.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminDto {
//         @Id
        private Integer employeeId;

        @NotBlank(message = "Employee name cannot be empty")
        private String employeeName;

        @Email(message = "Invalid email format")
        private String email;

        @NotBlank(message = "Role is required (ADMIN or EMPLOYEE)")
        private String role;

        @NotBlank(message = "Password cannot be empty")
        private String password;
    }

