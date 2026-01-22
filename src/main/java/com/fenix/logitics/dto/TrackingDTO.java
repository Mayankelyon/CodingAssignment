package com.fenix.logitics.dto;


import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TrackingDTO {
    private String trackingId;
    private String tenantId;
    private String fulfillmentId;
    private String trackingNumber;
    private String trackingUrl;
    private String carrier;
    private String trackingStatus;
    private Boolean isPrimary;
    private LocalDateTime lastEventAt;
    private Instant createdAt;
    private Instant updatedAt;

    private List<TrackingEventDTO> events;
}
