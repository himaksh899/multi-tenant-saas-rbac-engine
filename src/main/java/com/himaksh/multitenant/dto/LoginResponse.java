package com.himaksh.multitenant.dto;

// WHY? If login succeeds, this is the reply for that.
// FOR WHAT? So the user knows they have been logged in.
// CONNECTED WITH? AuthService login method will create and fill this object.

public class LoginResponse {

    // Stores the login response information
    private String message;
    private Long userId;
    private String name;
    private String email;
    private String role;
    private Long tenantId;
    private String companyName;

    // Constructor: receives values and stores them in the object's fields
    public LoginResponse(String message, Long userId, String name, String email,
                        String role, Long tenantId, String companyName) {

        this.message = message;
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.tenantId = tenantId;
        this.companyName = companyName;
    }

    // Getter: returns the message stored in the object
    public String getMessage() {
        return message;
    }

    // Setter: updates the message stored in the object
    public void setMessage(String message) {
        this.message = message;
    }

    // Getter: returns the user ID
    public Long getUserId() {
        return userId;
    }

    // Setter: updates the user ID
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    // Getter: returns the user's name
    public String getName() {
        return name;
    }

    // Setter: updates the user's name
    public void setName(String name) {
        this.name = name;
    }

    // Getter: returns the user's email
    public String getEmail() {
        return email;
    }

    // Setter: updates the user's email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter: returns the user's role
    public String getRole() {
        return role;
    }

    // Setter: updates the user's role
    public void setRole(String role) {
        this.role = role;
    }

    // Getter: returns the tenant ID
    public Long getTenantId() {
        return tenantId;
    }

    // Setter: updates the tenant ID
    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    // Getter: returns the company name
    public String getCompanyName() {
        return companyName;
    }

    // Setter: updates the company name
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}