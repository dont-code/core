package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportFilterOperator {
    Equal("="),
    NotEqual("!="),
    LessThan("<"),
    LessThanOrEqual("<="),
    GreaterThan(">"),
    GreaterThanOrEqual(">="),
    Contains("contains"),
    In("in"),
    Between("between");

    private final String value;

    DontCodeReportFilterOperator(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportFilterOperator fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportFilterOperator operator : values()) {
            if (operator.value.equalsIgnoreCase(value)) return operator;
        }
        throw new IllegalArgumentException("Unknown report filter operator: " + value);
    }
}
