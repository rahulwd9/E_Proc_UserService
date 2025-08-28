package com.user.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private  String username;
    @Column(nullable = false, unique = true, length = 100)
    private  String email;
    @Column(length = 15)
    private String phone;
    @Column(nullable = false, length = 20)
    private  String role;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    @PrePersist
    public void prePersist() { createdAt = updatedAt = LocalDateTime.now(); }


    @PreUpdate
    public void preUpdate() { updatedAt = LocalDateTime.now(); }


}
