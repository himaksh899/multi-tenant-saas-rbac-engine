package com.himaksh.multitenant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "tenants")
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This field is column and these are its rules
    @Column(nullable = false) // This can't be null
    private String name;

    @Column(nullable = false, unique = true) // Can't be null and it should be unique
    private String slug; // Slug means an identity for a company like a username

    @Column(name = "Created_at", nullable = false) // when company is created at
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getSlug(){
        return slug;
    }

    public void setSlug(String slug){
        this.slug = slug;
    }

    public LocalDateTime getTime(){
        return createdAt;
    }

}