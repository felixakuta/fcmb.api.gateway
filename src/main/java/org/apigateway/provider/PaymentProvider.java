package org.apigateway.provider;


import org.apigateway.model.Payment;
public interface PaymentProvider {
    String getName();
    double getFeePercentage();

    boolean supportsPaymentMethod(String method);

    ProviderResponse process(Payment payment);
}



