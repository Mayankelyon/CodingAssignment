package com.fenix.logitics.service;


import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Order;
import com.fenix.logitics.entity.OrderItem;
import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public OrderItem upsertOrderItem(
            Tenant tenant,
            Order order,
            String externalLineItemId,
            String sku,
            String title,
            int quantityOrdered,
            BigDecimal unitPrice
    ) {
        Optional<OrderItem> optionalItem = orderItemRepository
                .findByTenantAndOrderAndExternalLineItemId(tenant, order, externalLineItemId);

        if (optionalItem.isPresent()) {
            OrderItem existing = optionalItem.get();
            existing.setSku(sku);
            existing.setTitle(title);
            existing.setQuantityOrdered(quantityOrdered);
            existing.setUnitPrice(unitPrice);
            return orderItemRepository.save(existing);
        }

        OrderItem item = new OrderItem();
        item.setOrderItemId(UUID.randomUUID());
        item.setTenant(tenant);
        item.setOrder(order);
        item.setExternalLineItemId(externalLineItemId);
        item.setSku(sku);
        item.setTitle(title);
        item.setQuantityOrdered(quantityOrdered);
        item.setUnitPrice(unitPrice);

        return orderItemRepository.save(item);
    }
}
