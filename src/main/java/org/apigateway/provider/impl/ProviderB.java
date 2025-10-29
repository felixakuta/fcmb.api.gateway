package org.apigateway.provider.impl;

import lombok.Data;
import org.apigateway.model.Payment;
import org.apigateway.provider.PaymentProvider;
import org.apigateway.provider.ProviderResponse;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;

@Data
@Component("providerB")
public class ProviderB implements PaymentProvider {
    private final String name = "ProviderB";
    private final double feePercentage = 2.5;
    private final Set<String> supported = Set.of("CREDIT_CARD", "BANK_TRANSFER");

    @Override
    public boolean supportsPaymentMethod(String method) {
        return supported.contains(method);
    }

    @Override
    public ProviderResponse process(Payment payment) {
        if (Math.random() < 0.9) {
            return ProviderResponse.success(UUID.randomUUID().toString());
        }
        return ProviderResponse.failure("ProviderB simulated failure");
    }
}
