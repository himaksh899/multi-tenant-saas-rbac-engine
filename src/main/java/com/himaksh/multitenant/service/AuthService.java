package com.himaksh.multitenant.service;

import com.himaksh.multitenant.dto.RegisterTenantRequest;
import com.himaksh.multitenant.dto.RegisterTenantResponse;
import com.himaksh.multitenant.entity.Role;
import com.himaksh.multitenant.entity.Tenant;
import com.himaksh.multitenant.entity.User;
import com.himaksh.multitenant.repository.TenantRepository;
import com.himaksh.multitenant.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.himaksh.multitenant.dto.LoginRequest;
import com.himaksh.multitenant.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


// J    ab register ki request aayegi, ye class woh saara kaam karegi jo subah flow mein dekha tha
// slug banana, password ka hash banana, company aur uske Admin ko database mein save karna.
// Ye register ka dimaag hai.
@Service
public class AuthService {

    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(TenantRepository tenantRepository,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterTenantResponse registerTenant(RegisterTenantRequest request){
        String slug = makeSlug(request.getCompanyName());

        String baseSlug = slug;
        int counter = 2;

        while(tenantRepository.existsBySlug(slug)){
            slug = baseSlug + "-" + counter;
            counter++;
        }
        // Create Tenant object
        Tenant tenant = new Tenant();
        tenant.setName(request.getCompanyName());
        tenant.setSlug(slug);

        // Save Tenant in database
        Tenant savedTenant = tenantRepository.save(tenant);
        User admin = new User();
        admin.setName(request.getAdminName());
        admin.setEmail(request.getEmail());
        admin.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        admin.setRole(Role.ADMIN);
        admin.setTenant(savedTenant);
        User savedAdmin = userRepository.save(admin);

        return new RegisterTenantResponse(
        savedTenant.getId(),
        savedTenant.getName(),
        savedTenant.getSlug(),
        savedAdmin.getName(),
        savedAdmin.getEmail(),
        savedAdmin.getRole().name());      
    }
    private String makeSlug(String companyName) {
    return companyName.toLowerCase()
            .trim()
            .replaceAll("[^a-z0-9]+", "-")
            .replaceAll("^-+|-+$", "");
    }   
    
    // "This is a public method named login that 
    // takes a LoginRequest object as input and returns a LoginResponse object as output."
    public LoginResponse login(LoginRequest request){
        // Here tenant, object stores the company's information which we get from slug and compared to our database by performing tenantRepository operations.
        Tenant tenant = tenantRepository.findBySlug(request.getSlug()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid slug, email or password"));

        User user = userRepository.findByEmailAndTenantId(request.getEmail(), tenant.getId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid slug, email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid slug, email or password");
    }
    
    return new LoginResponse(
            "Login successful",
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole().name(),
            tenant.getId(),
            tenant.getName());
    }   
}
