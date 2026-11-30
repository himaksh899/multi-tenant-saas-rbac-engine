package com.himaksh.multitenant.repository;

import com.himaksh.multitenant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Take user whose type is long
public interface UserRepository extends JpaRepository<User, Long> {

    // Find the user by email and tenant ID both
    Optional<User> findByEmailAndTenantId(String email, Long tenantId);
}