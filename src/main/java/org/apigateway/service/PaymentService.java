package org.apigateway.service;

import lombok.RequiredArgsConstructor;
import org.apigateway.dto.ProcessPaymentRequest;
import org.apigateway.dto.ProcessPaymentResponse;
import org.apigateway.model.Payment;
import org.apigateway.model.PaymentStatus;
import org.apigateway.provider.PaymentProvider;
import org.apigateway.provider.PaymentProviderFactory;
import org.apigateway.provider.ProviderResponse;
import org.apigateway.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final RoutingService routingService;
    private final PaymentRepository repository;
    private final FraudService fraudService;
    private final AnalyticsService analyticsService;

    public ProcessPaymentResponse processPayment(ProcessPaymentRequest request) {
        // Fraud check
        if (fraudService.isFraudulent(request)) {
            return new ProcessPaymentResponse(null, "FAILED", null, "Fraud detected");
        }

        // Build payment object
        Payment payment = Payment.builder()
                .merchantId(request.getMerchantId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .country(request.getCustomerCountry())
                .paymentMethodType(request.getPaymentMethod().getType())
                .status(PaymentStatus.PENDING)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        repository.save(payment);

        // Routing + failover
        List<PaymentProvider> candidates = routingService.routeCandidates(payment);
        for (PaymentProvider provider : candidates) {
            ProviderResponse res = provider.process(payment);
            if (res.isSuccess()) {
                payment.setStatus(PaymentStatus.SUCCESS);
                payment.setProviderUsed(provider.getName());
                payment.setUpdatedAt(Instant.now());
                repository.save(payment);

                analyticsService.recordSuccess(provider.getName());
                return new ProcessPaymentResponse(payment.getId(), "SUCCESS", provider.getName(), "Payment processed successfully");
            } else {
                analyticsService.recordFailure(provider.getName());
            }
        }

        payment.setStatus(PaymentStatus.FAILED);
        repository.save(payment);
        return new ProcessPaymentResponse(payment.getId(), "FAILED", null, "All providers failed");
    }

    public Optional<Payment> getPaymentStatus(String paymentId) {
        return repository.findById(paymentId);
    }

    public boolean refundPayment(String paymentId, String reason) {
        return repository.findById(paymentId).map(payment -> {
            payment.setStatus(PaymentStatus.REFUNDED);
            payment.setUpdatedAt(Instant.now());
            repository.save(payment);
            return true;
        }).orElse(false);
    }

    public String generateReconciliationReport() {
        // In real life: query DB + exchange rates
        long total = repository.count();
        long success = repository.findAll().stream().filter(p -> p.getStatus() == PaymentStatus.SUCCESS).count();
        return "Reconciliation Report: total=" + total + ", success=" + success;
    }
}
