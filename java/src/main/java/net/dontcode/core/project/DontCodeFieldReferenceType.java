package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeFieldReferenceType {
    ManyToOne("ManyToOne");

    private final String value;

    DontCodeFieldReferenceType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeFieldReferenceType fromValue(String value) {
        if (value == null) return null;
        String normalized = value.replace("-", "").replace("_", "").toLowerCase();
        for (DontCodeFieldReferenceType type : values()) {
            if (type.value.replace("-", "").replace("_", "").equalsIgnoreCase(normalized)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown reference type: " + value);
    }
}
