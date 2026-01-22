package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.OrderItem;
import com.fenix.logitics.entity.Tenant;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {

    Optional<OrderItem> findByTenantAndOrderAndExternalLineItemId(Tenant tenant, Order order, String externalLineItemId);
}
