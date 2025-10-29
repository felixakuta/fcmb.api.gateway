package org.apigateway.provider.impl;

import lombok.Data;
import org.apigateway.model.Payment;
import org.apigateway.provider.PaymentProvider;
import org.apigateway.provider.ProviderResponse;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;

@Data
@Component("providerC")
public class ProviderC implements PaymentProvider {
    private final String name = "ProviderC";
    private final double feePercentage = 1.8;
    private final Set<String> supported = Set.of("MOBILE", "CREDIT_CARD");

    @Override
    public boolean supportsPaymentMethod(String method) {
        return supported.contains(method);
    }

    @Override
    public ProviderResponse process(Payment payment) {
        if (Math.random() < 0.95) {
            return ProviderResponse.success(UUID.randomUUID().toString());
        }
        return ProviderResponse.failure("ProviderC simulated failure");
    }
}
