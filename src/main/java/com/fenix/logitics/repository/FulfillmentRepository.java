package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Fulfillment;
import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.Tenant;

@Repository
public interface FulfillmentRepository extends JpaRepository<Fulfillment, UUID> {

    Optional<Fulfillment> findByTenantAndOrderAndExternalFulfillmentId(Tenant tenant, Order order, String externalFulfillmentId);
}
