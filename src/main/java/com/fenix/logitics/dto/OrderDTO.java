package com.fenix.logitics.dto;


import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderDTO {
    private String orderId;
    private String tenantId;
    private String storeId;
    private String externalOrderId;
    private String externalOrderNumber;
    private String orderStatus;
    private String financialStatus;
    private String fulfillmentStatus;
    private String customerEmail;
    private Double orderTotalAmount;
    private String currency;
    private LocalDateTime orderCreatedAt;
    private LocalDateTime orderUpdatedAt;
    private Instant ingestedAt;
    private String rawPayloadJson;

    private List<OrderItemDTO> items;
}
