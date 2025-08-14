package com.securefinancial.data_aggregator.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class FinancialRecord {
    private String id;
    private String sourceApi;
    private String recordType; // e.g., "transaction", "balance", "investment"
    private LocalDateTime timestamp;
    private BigDecimal amount;
    private String currency;
    private String description;

    public FinancialRecord(String id, String sourceApi, String recordType, LocalDateTime timestamp, BigDecimal amount, String currency, String description) {
        this.id = id;
        this.sourceApi = sourceApi;
        this.recordType = recordType;
        this.timestamp = timestamp;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
    }

    // Getters
    public String getId() { return id; }
    public String getSourceApi() { return sourceApi; }
    public String getRecordType() { return recordType; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getDescription() { return description; }

    // Setters (if mutable, for simplicity let's keep it immutable for now, remove setters if truly immutable)
    // For now, let's include setters for potential future use or ORM mapping convenience
    public void setId(String id) { this.id = id; }
    public void setSourceApi(String sourceApi) { this.sourceApi = sourceApi; }
    public void setRecordType(String recordType) { this.recordType = recordType; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FinancialRecord that = (FinancialRecord) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(sourceApi, that.sourceApi) &&
               Objects.equals(recordType, that.recordType) &&
               Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(amount, that.amount) &&
               Objects.equals(currency, that.currency) &&
               Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sourceApi, recordType, timestamp, amount, currency, description);
    }

    @Override
    public String toString() {
        return "FinancialRecord{" +
               "id='" + id + '\'' +
               ", sourceApi='" + sourceApi + '\'' +
               ", recordType='" + recordType + '\'' +
               ", timestamp=" + timestamp +
               ", amount=" + amount +
               ", currency='" + currency + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
