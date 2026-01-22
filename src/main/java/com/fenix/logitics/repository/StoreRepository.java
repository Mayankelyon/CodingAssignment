package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Store;
import com.fenix.logitics.entity.Tenant;

@Repository
public interface StoreRepository extends JpaRepository<Store, UUID> {

    Optional<Store> findByTenantAndStoreCode(Tenant tenant, String storeCode);
}
