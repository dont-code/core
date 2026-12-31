package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportSortDirection {
    None("None"),
    Ascending("Ascending"),
    Descending("Descending");

    private final String value;

    DontCodeReportSortDirection(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportSortDirection fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportSortDirection direction : values()) {
            if (direction.value.equalsIgnoreCase(value)) return direction;
        }
        throw new IllegalArgumentException("Unknown report sort direction: " + value);
    }
}
