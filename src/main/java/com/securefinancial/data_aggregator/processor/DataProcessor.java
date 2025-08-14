package com.securefinancial.data_aggregator.processor;

import com.securefinancial.data_aggregator.model.FinancialRecord;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for processing raw financial records.
 * Implementations will define specific processing logic, e.g., validation, enrichment, aggregation.
 */
public interface DataProcessor {

    /**
     * Processes a list of raw financial records.
     * The processing can involve validation, transformation, or enrichment.
     *
     * @param records The list of FinancialRecord objects to process.
     * @return A CompletableFuture that will complete with a list of processed FinancialRecord objects.
     */
    CompletableFuture<List<FinancialRecord>> processRecords(List<FinancialRecord> records);
}
