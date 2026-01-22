package com.fenix.logitics.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.repository.TenantRepository;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Transactional
    public Tenant upsertTenant(String tenantName) {
        Optional<Tenant> optionalTenant = tenantRepository.findByTenantName(tenantName);

        if (optionalTenant.isPresent()) {
            // Tenant exists, return it
            return optionalTenant.get();
        }

        // Create new Tenant
        Tenant tenant = new Tenant();
        tenant.setTenantId(UUID.randomUUID());
        tenant.setTenantName(tenantName);
        tenant.setStatus("ACTIVE");

        return tenantRepository.save(tenant);
    }

    public Optional<Tenant> getById(UUID tenantId) {
        return tenantRepository.findById(tenantId);
    }
}
