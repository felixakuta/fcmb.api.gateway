package org.apigateway.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ProcessPaymentResponse {
    public String paymentId;
    public String status;
    public String provider;
    public String message;
}
