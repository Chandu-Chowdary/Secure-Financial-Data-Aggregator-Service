package com.securefinancial.data_aggregator.api;

import com.securefinancial.data_aggregator.model.FinancialRecord;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * A concrete implementation of ApiClient for interacting with a hypothetical third-party financial API.
 */
public class ThirdPartyApiClient implements ApiClient {

    private final String baseUrl;
    private final String apiKey;

    public ThirdPartyApiClient(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    @Override
    public CompletableFuture<List<FinancialRecord>> fetchFinancialData(String endpoint, Map<String, String> params) {
        // In a real application, this would involve HTTP requests to the third-party API.
        // For now, we'll return a mock future with some dummy data.
        System.out.println("Simulating API call to: " + baseUrl + endpoint + " with params: " + params);

        return CompletableFuture.supplyAsync(() -> {
            // Simulate network delay
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return Collections.emptyList();
            }

            // Return dummy data
            FinancialRecord record1 = new FinancialRecord(
                    "TRX001", "ThirdPartyAPI", "transaction",
                    LocalDateTime.now().minusHours(2), new BigDecimal("100.50"), "USD", "Online Purchase"
            );
            FinancialRecord record2 = new FinancialRecord(
                    "TRX002", "ThirdPartyAPI", "balance",
                    LocalDateTime.now().minusMinutes(30), new BigDecimal("5000.00"), "USD", "Account Balance"
            );
            return List.of(record1, record2);
        });
    }
}
