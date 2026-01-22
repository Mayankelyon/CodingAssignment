package com.fenix.logitics.dto;

import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TrackingEventDTO {
    private String trackingEventId;
    private String tenantId;
    private String trackingId;
    private LocalDateTime eventTime;
    private String eventCode;
    private String eventDescription;
    private String eventCity;
    private String eventState;
    private String eventCountry;
    private String eventZip;
    private String source;
    private String eventHash;
    private Instant createdAt;
}
