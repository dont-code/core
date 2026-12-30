package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportAggregateOperation {
    Count("Count"),
    Sum("Sum"),
    Average("Average"),
    Minimum("Minimum"),
    Maximum("Maximum");

    private final String value;

    DontCodeReportAggregateOperation(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportAggregateOperation fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportAggregateOperation operation : values()) {
            if (operation.value.equalsIgnoreCase(value)) return operation;
        }
        throw new IllegalArgumentException("Unknown report aggregate operation: " + value);
    }
}
