package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A single aggregate computed for a report group. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportAggregate(
        @JsonProperty("field") String field,
        @JsonProperty("operation") DontCodeReportAggregateOperation operation,
        @JsonProperty("label") String label,
        @JsonProperty("type") String type) {

    @JsonCreator
    public DontCodeReportAggregate {
    }
}
