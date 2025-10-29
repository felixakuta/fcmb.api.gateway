package org.apigateway.provider.impl;

import lombok.Data;
import org.apigateway.model.Payment;
import org.apigateway.provider.PaymentProvider;
import org.apigateway.provider.ProviderResponse;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;

@Data
@Component("providerA")
public class ProviderA implements PaymentProvider {
    private final String name = "ProviderA";
    private final double feePercentage = 3.0;
    private final Set<String> supported = Set.of("CREDIT_CARD", "PAYPAL");

    @Override
    public boolean supportsPaymentMethod(String method) {
        return supported.contains(method);
    }

    @Override
    public ProviderResponse process(Payment payment) {
        // mock: succeed 85% of time
        if (Math.random() < 0.85) {
            return ProviderResponse.success(UUID.randomUUID().toString());
        }
        return ProviderResponse.failure("ProviderA simulated failure");
    }
}
