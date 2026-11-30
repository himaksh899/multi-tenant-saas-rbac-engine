package com.himaksh.multitenant.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

// Marks this class as a database entity
@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames={"tenant_id", "email"})) // Maps to users table
public class User {

    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates ID
    private Long id;

    @Column(nullable = false) // Name cannot be NULL
    private String name;

    @Column(nullable = false) // Email uniqueness will be per tenant
    private String email;

    @Column(nullable = false)
    private String passwordHash; // Stores BCrypt hash, never plain password

    @Enumerated(EnumType.STRING) // Stores enum name (ADMIN/USER)
    @Column(nullable = false)
    private Role role;

    @ManyToOne // Multiple users can belong to one tenant
    @JoinColumn(name = "tenant_id", nullable = false) // Foreign key to Tenant
    private Tenant tenant;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // Creation timestamp


    // Getters and Setters

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}