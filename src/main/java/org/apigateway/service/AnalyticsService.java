package org.apigateway.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class AnalyticsService {

    private final ConcurrentHashMap<String, AtomicInteger> successCount = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicInteger> failureCount = new ConcurrentHashMap<>();

    public void recordSuccess(String provider) {
        successCount.computeIfAbsent(provider, k -> new AtomicInteger(0)).incrementAndGet();
    }

    public void recordFailure(String provider) {
        failureCount.computeIfAbsent(provider, k -> new AtomicInteger(0)).incrementAndGet();
    }

    public String getReport() {
        return "Success=" + successCount + ", Failures=" + failureCount;
    }
}
