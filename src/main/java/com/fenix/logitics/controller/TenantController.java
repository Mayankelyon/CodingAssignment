package com.fenix.logitics.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics.service.TenantService;
import com.fenix.logitics.dto.TenantDTO;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @PostMapping
    public ResponseEntity<TenantDTO> createTenant(@RequestBody TenantDTO tenantDTO) {
        TenantDTO created = tenantService.createTenant(tenantDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{tenantId}")
    public ResponseEntity<TenantDTO> getTenant(@PathVariable String tenantId) {
        TenantDTO tenant = tenantService.getTenant(tenantId);
        return ResponseEntity.ok(tenant);
    }

    @GetMapping
    public ResponseEntity<List<TenantDTO>> getAllTenants() {
        List<TenantDTO> tenants = tenantService.getAllTenants();
        return ResponseEntity.ok(tenants);
    }

    @PutMapping("/{tenantId}")
    public ResponseEntity<TenantDTO> updateTenant(
            @PathVariable String tenantId,
            @RequestBody TenantDTO tenantDTO
    ) {
        TenantDTO updated = tenantService.updateTenant(tenantId, tenantDTO);
        return ResponseEntity.ok(updated);
    }
}
