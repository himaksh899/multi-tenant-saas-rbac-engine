
package com.himaksh.multitenant.controller;

import com.himaksh.multitenant.dto.LoginRequest;
import com.himaksh.multitenant.dto.LoginResponse;
// Data coming from frontend
import com.himaksh.multitenant.dto.RegisterTenantRequest;

// Data going back to frontend
import com.himaksh.multitenant.dto.RegisterTenantResponse;

// Service that handles actual registration logic
import com.himaksh.multitenant.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.himaksh.multitenant.dto.LoginRequest;
import com.himaksh.multitenant.dto.LoginResponse;

// Tells Spring this class handles API requests.
// Returned Java objects are automatically converted into JSON.
@RestController

// Common URL for all APIs inside this controller: /api/auth
@RequestMapping("/api/auth")
public class AuthController {

    // Reference to AuthService
    private final AuthService authService;

    // Spring automatically provides the AuthService object
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register-tenant")

    // Handles POST request at /api/auth/register-tenant

    // Returns HTTP 201 (Created) when registration succeeds


    @ResponseStatus(HttpStatus.CREATED)

    public RegisterTenantResponse registerTenant(
            @Valid @RequestBody RegisterTenantRequest request) {

        // Converts incoming JSON into RegisterTenantRequest object
        // @Valid checks the request data
        // Sends the request to AuthService for actual registration
        // Receives the response and returns it to the frontend
        return authService.registerTenant(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
