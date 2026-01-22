package com.fenix.logitics.entity;



import com.vladmihalcea.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_order_external", columnNames = {"tenant_id", "store_id", "external_order_id"})
       },
       indexes = {
           @Index(name = "idx_orders_tenant_updated", columnList = "tenant_id, order_updated_at"),
           @Index(name = "idx_orders_store_updated", columnList = "store_id, order_updated_at"),
           @Index(name = "idx_orders_tenant_number", columnList = "tenant_id, external_order_number")
       }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @Column(name = "order_id", columnDefinition = "BINARY(16)")
    @JdbcTypeCode(SqlTypes.BINARY)
    private UUID orderId;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_orders_tenant"))
    @JdbcTypeCode(SqlTypes.BINARY)
    private Tenant tenant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_orders_store"))
    @JdbcTypeCode(SqlTypes.BINARY)
    private Store store;

    // External identifiers
    @Column(name = "external_order_id", nullable = false, length = 128)
    private String externalOrderId;

    @Column(name = "external_order_number", length = 128)
    private String externalOrderNumber;

    // Status enums
    public enum OrderStatus { CREATED, CANCELLED, CLOSED }
    public enum FinancialStatus { UNKNOWN, PENDING, PAID, PARTIALLY_PAID, REFUNDED, PARTIALLY_REFUNDED, VOIDED }
    public enum FulfillmentStatus { UNFULFILLED, PARTIAL, FULFILLED, CANCELLED, UNKNOWN }

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false)
    private OrderStatus orderStatus = OrderStatus.CREATED;

    @Enumerated(EnumType.STRING)
    @Column(name = "financial_status", nullable = false)
    private FinancialStatus financialStatus = FinancialStatus.UNKNOWN;

    @Enumerated(EnumType.STRING)
    @Column(name = "fulfillment_status", nullable = false)
    private FulfillmentStatus fulfillmentStatus = FulfillmentStatus.UNKNOWN;

    // Customer info
    @Column(name = "customer_email", length = 320)
    private String customerEmail;

    // Amount
    @Column(name = "order_total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal orderTotalAmount = BigDecimal.ZERO;

    @Column(name = "currency", length = 3)
    private String currency;

    // Timestamps
    @Column(name = "order_created_at")
    private LocalDateTime orderCreatedAt;

    @Column(name = "order_updated_at")
    private LocalDateTime orderUpdatedAt;

    @Column(name = "ingested_at", nullable = false, updatable = false)
    private LocalDateTime ingestedAt = LocalDateTime.now();

    // JSON payload
    @org.hibernate.annotations.Type(JsonType.class)
    @Column(name = "raw_payload_json", columnDefinition = "json")
    private String rawPayloadJson;

    // One-to-many relationship with order_items
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

    // One-to-many relationship with fulfillments
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Fulfillment> fulfillments;

}
