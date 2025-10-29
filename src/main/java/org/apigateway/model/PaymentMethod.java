package org.apigateway.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;

@Data
public class PaymentMethod {
    @NotBlank
    private String type; // CREDIT_CARD, BANK_TRANSFER, MOBILE, PAYPAL
    private Map<String,Object> details;
}
