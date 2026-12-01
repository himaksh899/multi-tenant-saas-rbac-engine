package com.himaksh.multitenant.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// WHAT IS THIS FILE FOR? WHAT DOES IT DO? We need three things from the login - Slug, email and password. 
// This is the box that takes three things inside our app
// WHY DO WE NEED THIS? so that fulfilled data reaches to the controller while the empty data stops at the door itself.
// WHERE WE WILL CONNECT THIS? With the Auth controller ahead.

public class LoginRequest{

    @NotBlank 
    private String slug;

    @NotBlank
    @Email 
    private String email;

    @NotBlank
    private String password;

    public String getSlug(){
        return slug;
    }

    public void setSlug(String slug){
        this.slug = slug;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }
}