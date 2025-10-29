package org.apigateway.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.apigateway.model.OrderDetails;
import org.apigateway.model.PaymentMethod;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class ProcessPaymentRequest {
    @NotBlank private String merchantId;
    @NotNull @DecimalMin("0.0") private BigDecimal amount;
    @NotBlank private String currency;
    @NotBlank private String customerCountry;
    @NotNull private PaymentMethod paymentMethod;
    private OrderDetails orderDetails;
}
