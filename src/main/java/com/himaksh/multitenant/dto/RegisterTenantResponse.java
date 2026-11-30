package com.himaksh.multitenant.dto;

public class RegisterTenantResponse {

    private Long tenantId;
    private String companyName;
    private String slug;
    private String adminName;
    private String adminEmail;
    private String role;

    // Constructor
    public RegisterTenantResponse(Long tenantId, String companyName, String slug,
                                  String adminName, String adminEmail, String role) {

        this.tenantId = tenantId;
        this.companyName = companyName;
        this.slug = slug;
        this.adminName = adminName;
        this.adminEmail = adminEmail;
        this.role = role;
    }

    // Getters
    public Long getTenantId() {
        return tenantId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getSlug() {
        return slug;
    }

    public String getAdminName() {
        return adminName;
    }

    public String getAdminEmail() {
        return adminEmail;
    }

    public String getRole() {
        return role;
    }
}