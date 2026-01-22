package com.fenix.logitics.dto;


import lombok.*;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StoreDTO {
    private String storeId; // UUID
    private String tenantId;
    private String storeCode;
    private String storeName;
    private String platform;
    private String timezone;
    private String currency;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}
