package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeProjectWorkflowSelectionFieldType {
    ClosestAfter("closest-after"),
    ClosestBefore("closest-before");

    private final String value;

    DontCodeProjectWorkflowSelectionFieldType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeProjectWorkflowSelectionFieldType fromValue(String value) {
        if (value == null) return null;
        for (DontCodeProjectWorkflowSelectionFieldType type : values()) {
            if (type.value.equalsIgnoreCase(value)) return type;
        }
        throw new IllegalArgumentException("Unknown selection field type: " + value);
    }
}
