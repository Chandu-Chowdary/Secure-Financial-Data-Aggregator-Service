package com.securefinancial.data_aggregator.processor;

import com.securefinancial.data_aggregator.model.FinancialRecord;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * A simple implementation of DataProcessor for basic financial record processing.
 * This class can be extended for more complex validation, transformation, or enrichment logic.
 */
public class SimpleDataProcessor implements DataProcessor {

    @Override
    public CompletableFuture<List<FinancialRecord>> processRecords(List<FinancialRecord> records) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Simulating processing of " + records.size() + " financial records.");
            // Simulate processing time
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                // Optionally handle interruption by logging or rethrowing
                return records; // Return original records if interrupted
            }

            // Example of a simple transformation: convert descriptions to uppercase
            return records.stream()
                    .map(record -> {
                        String newDescription = record.getDescription() != null ? record.getDescription().toUpperCase() : null;
                        record.setDescription(newDescription); // Assuming setters are available and OK to modify
                        return record;
                    })
                    .collect(Collectors.toList());
        });
    }
}
