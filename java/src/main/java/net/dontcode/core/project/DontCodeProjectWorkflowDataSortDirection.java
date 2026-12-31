package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeProjectWorkflowDataSortDirection {
    ascending("ascending"),
    descending("descending");

    private final String value;

    DontCodeProjectWorkflowDataSortDirection(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeProjectWorkflowDataSortDirection fromValue(String value) {
        if (value == null) return null;
        for (DontCodeProjectWorkflowDataSortDirection direction : values()) {
            if (direction.value.equalsIgnoreCase(value)) return direction;
        }
        throw new IllegalArgumentException("Unknown workflow sort direction: " + value);
    }
}
