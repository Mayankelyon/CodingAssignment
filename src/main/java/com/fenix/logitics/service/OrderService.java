package com.fenix.logitics.service;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.Store;
import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order upsertOrder(
            Tenant tenant,
            Store store,
            String externalOrderId,
            String externalOrderNumber,
            String orderStatus,
            String financialStatus,
            String fulfillmentStatus,
            String customerEmail,
            BigDecimal orderTotalAmount,
            String currency,
            LocalDateTime orderCreatedAt,
            LocalDateTime orderUpdatedAt,
            String rawPayloadJson
    ) {
        Optional<Order> optionalOrder = orderRepository.findByTenantAndStoreAndExternalOrderId(tenant, store, externalOrderId);

        if (optionalOrder.isPresent()) {
            Order existing = optionalOrder.get();

            existing.setExternalOrderNumber(externalOrderNumber);
            existing.setOrderStatus(orderStatus);
            existing.setFinancialStatus(financialStatus);
            existing.setFulfillmentStatus(fulfillmentStatus);
            existing.setCustomerEmail(customerEmail);
            existing.setOrderTotalAmount(orderTotalAmount);
            existing.setCurrency(currency);

            if (existing.getOrderCreatedAt() == null && orderCreatedAt != null) {
                existing.setOrderCreatedAt(orderCreatedAt);
            }

            // mimic GREATEST logic
            if (orderUpdatedAt != null && (existing.getOrderUpdatedAt() == null || existing.getOrderUpdatedAt().isBefore(orderUpdatedAt))) {
                existing.setOrderUpdatedAt(orderUpdatedAt);
            }

            existing.setRawPayloadJson(rawPayloadJson);
            existing.setIngestedAt(LocalDateTime.now());

            return orderRepository.save(existing);
        }

        Order order = new Order();
        order.setOrderId(UUID.randomUUID());
        order.setTenant(tenant);
        order.setStore(store);
        order.setExternalOrderId(externalOrderId);
        order.setExternalOrderNumber(externalOrderNumber);
        order.setOrderStatus(orderStatus);
        order.setFinancialStatus(financialStatus);
        order.setFulfillmentStatus(fulfillmentStatus);
        order.setCustomerEmail(customerEmail);
        order.setOrderTotalAmount(orderTotalAmount);
        order.setCurrency(currency);
        order.setOrderCreatedAt(orderCreatedAt);
        order.setOrderUpdatedAt(orderUpdatedAt);
        order.setRawPayloadJson(rawPayloadJson);
        order.setIngestedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }
}
