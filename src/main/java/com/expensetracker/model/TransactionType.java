package com.expensetracker.model;

/**
 * Enum representing types of financial transactions.
 */
public enum TransactionType {
    INCOME("income"),
    EXPENSE("expense");
    
    private final String value;
    
    TransactionType(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    /**
     * Convert string value to TransactionType enum.
     * @param value string value ("income" or "expense")
     * @return TransactionType enum
     */
    public static TransactionType fromString(String value) {
        for (TransactionType type : TransactionType.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown transaction type: " + value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}
