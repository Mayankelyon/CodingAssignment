package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.Store;
import com.fenix.logitics.entity.Tenant;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    Optional<Order> findByTenantAndStoreAndExternalOrderId(Tenant tenant, Store store, String externalOrderId);
}
