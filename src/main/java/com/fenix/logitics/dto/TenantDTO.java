package com.fenix.logitics.dto;


import lombok.*;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TenantDTO {
    private String tenantId; // UUID as string
    private String tenantName;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}
