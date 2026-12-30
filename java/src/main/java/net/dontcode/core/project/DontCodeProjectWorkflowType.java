package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeProjectWorkflowType {
    ListDetail("list-detail"),
    Carousel("carousel"),
    Report("report");

    private final String value;

    DontCodeProjectWorkflowType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeProjectWorkflowType fromValue(String value) {
        if (value == null) return null;
        for (DontCodeProjectWorkflowType type : values()) {
            if (type.value.equalsIgnoreCase(value)) return type;
        }
        throw new IllegalArgumentException("Unknown workflow type: " + value);
    }
}
