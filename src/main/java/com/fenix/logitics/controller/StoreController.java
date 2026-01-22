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

import com.example.logistics.service.StoreService;
import com.fenix.logitics.dto.StoreDTO;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @PostMapping
    public ResponseEntity<StoreDTO> createStore(@RequestBody StoreDTO storeDTO) {
        StoreDTO created = storeService.createStore(storeDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{storeId}")
    public ResponseEntity<StoreDTO> getStore(@PathVariable String storeId) {
        StoreDTO store = storeService.getStore(storeId);
        return ResponseEntity.ok(store);
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<StoreDTO>> getStoresByTenant(@PathVariable String tenantId) {
        List<StoreDTO> stores = storeService.getStoresByTenant(tenantId);
        return ResponseEntity.ok(stores);
    }

    @PutMapping("/{storeId}")
    public ResponseEntity<StoreDTO> updateStore(
            @PathVariable String storeId,
            @RequestBody StoreDTO storeDTO
    ) {
        StoreDTO updated = storeService.updateStore(storeId, storeDTO);
        return ResponseEntity.ok(updated);
    }
}
