package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeProjectWorkflowDataSortType {
    field("field"),
    metadata("metadata");

    private final String value;

    DontCodeProjectWorkflowDataSortType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeProjectWorkflowDataSortType fromValue(String value) {
        if (value == null) return null;
        for (DontCodeProjectWorkflowDataSortType type : values()) {
            if (type.value.equalsIgnoreCase(value)) return type;
        }
        throw new IllegalArgumentException("Unknown workflow sort type: " + value);
    }
}
