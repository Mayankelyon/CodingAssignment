package com.fenix.logitics.dto;


import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItemDTO {
    private String orderItemId;
    private String tenantId;
    private String orderId;
    private String externalLineItemId;
    private String sku;
    private String title;
    private Integer quantityOrdered;
    private Double unitPrice;
}
