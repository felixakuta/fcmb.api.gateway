package org.apigateway.service;

import org.apigateway.dto.ProcessPaymentRequest;
import org.springframework.stereotype.Service;

@Service
public class FraudService {
    public boolean isFraudulent(ProcessPaymentRequest request) {
        // Very naive fraud check: reject transactions over $10,000
        return request.getAmount().doubleValue() > 10000;
    }
}
