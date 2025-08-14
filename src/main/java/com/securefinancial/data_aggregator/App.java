package com.securefinancial.data_aggregator;

import com.securefinancial.data_aggregator.api.ThirdPartyApiClient;
import com.securefinancial.data_aggregator.model.FinancialRecord;
import com.securefinancial.data_aggregator.processor.SimpleDataProcessor;
import com.securefinancial.data_aggregator.service.FinancialDataService;

import java.util.List;
import java.util.Map;

/**
 * Main application class for the Secure Financial Data Aggregator Service.
 * This class demonstrates the data aggregation flow.
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Starting Secure Financial Data Aggregator Service...");

        // Initialize API Client and Data Processor
        ThirdPartyApiClient apiClient = new ThirdPartyApiClient("https://api.example.com", "YOUR_API_KEY");
        SimpleDataProcessor dataProcessor = new SimpleDataProcessor();

        // Initialize Financial Data Service
        FinancialDataService financialDataService = new FinancialDataService(apiClient, dataProcessor);

        try {
            // Define a hypothetical endpoint and parameters
            String endpoint = "/transactions";
            Map<String, String> params = Map.of("userId", "123", "startDate", "2023-01-01");

            // Aggregate data asynchronously
            List<FinancialRecord> processedRecords = financialDataService.aggregateFinancialData(endpoint, params).join();

            System.out.println("\n--- Aggregation Complete ---");
            if (processedRecords.isEmpty()) {
                System.out.println("No records processed or an error occurred.");
            } else {
                System.out.println("Successfully processed " + processedRecords.size() + " records:");
                processedRecords.forEach(record -> System.out.println("- " + record));
            }

        } catch (Exception e) {
            System.err.println("Application encountered an error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Shutdown the executor service gracefully
            financialDataService.shutdown();
        }

        System.out.println("\nSecure Financial Data Aggregator Service Finished.");
    }
}
