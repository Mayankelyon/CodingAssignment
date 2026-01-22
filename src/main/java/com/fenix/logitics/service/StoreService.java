package com.fenix.logitics.service;


import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Store;
import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.repository.StoreRepository;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Transactional
    public Store upsertStore(Tenant tenant, String storeCode, String storeName, String platform, String timezone, String currency) {
        Optional<Store> optionalStore = storeRepository.findByTenantAndStoreCode(tenant, storeCode);

        if (optionalStore.isPresent()) {
            Store existing = optionalStore.get();
            existing.setStoreName(storeName);
            existing.setPlatform(platform);
            existing.setTimezone(timezone);
            existing.setCurrency(currency);
            existing.setStatus("ACTIVE");
            return storeRepository.save(existing);
        }

        Store store = new Store();
        store.setStoreId(UUID.randomUUID());
        store.setTenant(tenant);
        store.setStoreCode(storeCode);
        store.setStoreName(storeName);
        store.setPlatform(platform);
        store.setTimezone(timezone);
        store.setCurrency(currency);
        store.setStatus("ACTIVE");

        return storeRepository.save(store);
    }
}
