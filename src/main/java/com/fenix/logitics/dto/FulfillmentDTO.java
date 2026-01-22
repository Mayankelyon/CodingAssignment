package com.fenix.logitics.dto;


import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class FulfillmentDTO {
    private String fulfillmentId;
    private String tenantId;
    private String orderId;
    private String externalFulfillmentId;
    private String fulfillmentStatus;
    private String carrier;
    private String serviceLevel;
    private String shipFromLocation;
    private LocalDateTime shippedAt;
    private LocalDateTime deliveredAt;
    private Instant createdAt;
    private Instant updatedAt;

    private List<TrackingDTO> trackingList;
}
