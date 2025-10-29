package org.apigateway.api;

import lombok.RequiredArgsConstructor;
import org.apigateway.dto.ProcessPaymentRequest;
import org.apigateway.dto.ProcessPaymentResponse;
import org.apigateway.model.Payment;
import org.apigateway.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ProcessPaymentResponse> processPayment(@RequestBody ProcessPaymentRequest request) {
        return ResponseEntity.ok(paymentService.processPayment(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPaymentStatus(@PathVariable String id) {
        Optional<Payment> payment = paymentService.getPaymentStatus(id);
        return payment.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/refund")
    public ResponseEntity<?> refundPayment(@PathVariable String id, @RequestParam(required = false) String reason) {
        boolean success = paymentService.refundPayment(id, reason);
        return success ? ResponseEntity.ok("Refund processed") : ResponseEntity.notFound().build();
    }

    @GetMapping("/reconciliation")
    public ResponseEntity<String> reconciliationReport() {
        return ResponseEntity.ok(paymentService.generateReconciliationReport());
    }
}


