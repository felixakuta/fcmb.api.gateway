package org.apigateway.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payment_tbl")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)

public class Payment {

    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String merchantId;

    @Column(nullable = false, scale = 2, precision = 19)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String paymentMethodType;
    @Transient
    private Map<String, Object> paymentMethodDetails;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status = PaymentStatus.PENDING;
    private String providerUsed;
    private Instant createdAt;
    private Instant updatedAt;
}
