
package com.example.leave_app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;
    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private String password; // stored as BCrypt hash

    private String role = "USER"; // default role


}
