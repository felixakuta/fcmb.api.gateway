package org.apigateway.model;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class OrderItem {
    private String itemId;
    private int quantity;
    @NotNull
    private BigDecimal unitPrice;
}
