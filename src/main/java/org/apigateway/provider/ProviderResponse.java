package org.apigateway.provider;

import lombok.Data;

@Data
public class ProviderResponse {
    private boolean success;
    private String providerTransactionId;
    private String message;

    public static ProviderResponse success(String txId) {
        ProviderResponse r = new ProviderResponse();
        r.success = true;
        r.providerTransactionId = txId;
        return r;
    }

    public static ProviderResponse failure(String msg) {
        ProviderResponse r = new ProviderResponse();
        r.success = false;
        r.message = msg;
        return r;
    }
}
