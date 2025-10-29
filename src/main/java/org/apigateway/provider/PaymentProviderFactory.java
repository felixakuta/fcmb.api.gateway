package org.apigateway.provider;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Component
public class PaymentProviderFactory {
    private final List<PaymentProvider> providers;

    public PaymentProviderFactory(List<PaymentProvider> providers) {
        this.providers = providers;
    }

    public List<PaymentProvider> sortedByCost() {
        return providers.stream()
                .sorted(Comparator.comparingDouble(PaymentProvider::getFeePercentage))
                .collect(Collectors.toList());
    }
}
