package com.securefinancial.data_aggregator.exception;

/**
 * Custom exception for errors related to financial data aggregation.
 */
public class FinancialDataException extends RuntimeException {

    public FinancialDataException(String message) {
        super(message);
    }

    public FinancialDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
