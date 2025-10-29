package org.apigateway.service;

import lombok.RequiredArgsConstructor;
import org.apigateway.model.Payment;
import org.apigateway.provider.PaymentProvider;
import org.apigateway.provider.PaymentProviderFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoutingService {

    private final PaymentProviderFactory providerFactory;

    public List<PaymentProvider> routeCandidates(Payment payment) {
        double amt = payment.getAmount().doubleValue();
        List<PaymentProvider> providers = new ArrayList<>();

        // Rule 1: Pick primary provider based on amount thresholds
        if (amt < 100) {
            providerFactory.getProviders().stream()
                    .filter(p -> p.getName().equals("ProviderA"))
                    .findFirst().ifPresent(providers::add);
        } else if (amt <= 1000) {
            providerFactory.getProviders().stream()
                    .filter(p -> p.getName().equals("ProviderB"))
                    .findFirst().ifPresent(providers::add);
        } else {
            providerFactory.getProviders().stream()
                    .filter(p -> p.getName().equals("ProviderC"))
                    .findFirst().ifPresent(providers::add);
        }

        // Rule 2: Failover - add others sorted by lowest fee
        providerFactory.sortedByCost().stream()
                .filter(p -> !providers.contains(p))
                .forEach(providers::add);

        return providers;
    }
}
