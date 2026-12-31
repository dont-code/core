package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A filter criterion applied to the report data source or a report section. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportFilter(
        @JsonProperty("field") String field,
        @JsonProperty("operator") DontCodeReportFilterOperator operator,
        @JsonProperty("value") Object value,
        @JsonProperty("type") String type) {

    @JsonCreator
    public DontCodeReportFilter {
    }
}
