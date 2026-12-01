package com.himaksh.multitenant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.himaksh.multitenant.entity.Tenant;

// JpaRepository<Tenant, Long> - This Repo is for Tenant and id type is long
// Repository database ke saath baat karne ka middleman hai. 
// JpaRepository ready-made operations deta hai aur hum method names se custom queries banwa sakte hain, bina SQL likhe.
public interface TenantRepository extends JpaRepository<Tenant, Long> {
    boolean existsBySlug(String slug);
    Optional<Tenant> findBySlug(String slug);
}
