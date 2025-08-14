package com.securefinancial.data_aggregator.service;

import com.securefinancial.data_aggregator.api.ApiClient;
import com.securefinancial.data_aggregator.model.FinancialRecord;
import com.securefinancial.data_aggregator.processor.DataProcessor;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Service responsible for orchestrating financial data aggregation.
 * It fetches data from various APIs and processes it.
 */
public class FinancialDataService {

    private final ApiClient apiClient;
    private final DataProcessor dataProcessor;
    private final ExecutorService executorService; // For managing multi-threaded tasks

    public FinancialDataService(ApiClient apiClient, DataProcessor dataProcessor) {
        this.apiClient = apiClient;
        this.dataProcessor = dataProcessor;
        // Initialize a fixed-size thread pool for demonstration.
        // In a real application, this would be configured more robustly (e.g., using Spring's TaskExecutor).
        this.executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    }

    /**
     * Aggregates financial data from a specified API endpoint.
     * This method demonstrates the ingestion and processing flow.
     *
     * @param endpoint The API endpoint to fetch data from.
     * @param params   Parameters for the API call.
     * @return A CompletableFuture that completes with the list of processed financial records.
     */
    public CompletableFuture<List<FinancialRecord>> aggregateFinancialData(String endpoint, Map<String, String> params) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Initiating data aggregation for endpoint: " + endpoint);
            try {
                // Step 1: Fetch data from API
                List<FinancialRecord> rawRecords = apiClient.fetchFinancialData(endpoint, params).join();
                System.out.println("Fetched " + rawRecords.size() + " raw records.");

                // Step 2: Process data
                List<FinancialRecord> processedRecords = dataProcessor.processRecords(rawRecords).join();
                System.out.println("Processed " + processedRecords.size() + " records.");

                return processedRecords;
            } catch (Exception e) {
                System.err.println("Error during financial data aggregation: " + e.getMessage());
                // In a real application, you'd handle this more robustly, possibly rethrowing a custom exception
                return List.of(); // Return empty list on error for now
            }
        }, executorService); // Execute on our dedicated thread pool
    }

    public void shutdown() {
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
            System.out.println("FinancialDataService executor shut down.");
        }
    }
}
