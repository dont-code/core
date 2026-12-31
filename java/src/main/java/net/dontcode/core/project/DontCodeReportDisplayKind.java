package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportDisplayKind {
    list("list"),
    table("table"),
    graph("graph");

    private final String value;

    DontCodeReportDisplayKind(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportDisplayKind fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportDisplayKind kind : values()) {
            if (kind.value.equalsIgnoreCase(value)) return kind;
        }
        throw new IllegalArgumentException("Unknown report display kind: " + value);
    }
}
