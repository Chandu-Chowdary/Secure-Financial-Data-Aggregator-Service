package com.securefinancial.data_aggregator.api;

import com.securefinancial.data_aggregator.model.FinancialRecord;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * ApiClient interface for interacting with various financial data APIs.
 * This interface defines the contract for fetching financial data.
 */
public interface ApiClient {

    /**
     * Fetches financial records asynchronously from a specific API endpoint.
     * Implementations will handle the actual API calls and data parsing.
     *
     * @param endpoint The specific API endpoint to fetch data from.
     * @param params   A map of query parameters for the API request.
     * @return A CompletableFuture that will complete with a list of FinancialRecord objects.
     */
    CompletableFuture<List<FinancialRecord>> fetchFinancialData(String endpoint, java.util.Map<String, String> params);
}
