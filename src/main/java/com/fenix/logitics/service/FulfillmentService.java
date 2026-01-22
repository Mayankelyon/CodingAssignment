package com.fenix.logitics.service;


import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Fulfillment;
import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.repository.FulfillmentRepository;

@Service
public class FulfillmentService {

    private final FulfillmentRepository fulfillmentRepository;

    public FulfillmentService(FulfillmentRepository fulfillmentRepository) {
        this.fulfillmentRepository = fulfillmentRepository;
    }

    @Transactional
    public Fulfillment upsertFulfillment(
            Tenant tenant,
            Order order,
            String externalFulfillmentId,
            String fulfillmentStatus,
            String carrier,
            String serviceLevel,
            String shipFromLocation,
            LocalDateTime shippedAt,
            LocalDateTime deliveredAt,
            String rawPayloadJson
    ) {
        Optional<Fulfillment> optional = fulfillmentRepository
                .findByTenantAndOrderAndExternalFulfillmentId(tenant, order, externalFulfillmentId);

        if (optional.isPresent()) {
            Fulfillment existing = optional.get();
            existing.setFulfillmentStatus(fulfillmentStatus);
            existing.setCarrier(carrier);
            existing.setServiceLevel(serviceLevel);
            existing.setShipFromLocation(shipFromLocation);
            existing.setShippedAt(shippedAt);
            existing.setDeliveredAt(deliveredAt);
            existing.setRawPayloadJson(rawPayloadJson);
            return fulfillmentRepository.save(existing);
        }

        Fulfillment fulfillment = new Fulfillment();
        fulfillment.setFulfillmentId(UUID.randomUUID());
        fulfillment.setTenant(tenant);
        fulfillment.setOrder(order);
        fulfillment.setExternalFulfillmentId(externalFulfillmentId);
        fulfillment.setFulfillmentStatus(fulfillmentStatus);
        fulfillment.setCarrier(carrier);
        fulfillment.setServiceLevel(serviceLevel);
        fulfillment.setShipFromLocation(shipFromLocation);
        fulfillment.setShippedAt(shippedAt);
        fulfillment.setDeliveredAt(deliveredAt);
        fulfillment.setRawPayloadJson(rawPayloadJson);

        return fulfillmentRepository.save(fulfillment);
    }
}
