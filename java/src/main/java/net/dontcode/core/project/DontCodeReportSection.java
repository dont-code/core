package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** A single visual section within a report (a table, list or chart). */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportSection(
        @JsonProperty("id") String id,
        @JsonProperty("title") String title,
        @JsonProperty("display") DontCodeReportDisplay display,
        @JsonProperty("filters") List<DontCodeReportFilter> filters,
        @JsonProperty("sortBy") List<DontCodeReportSort> sortBy,
        @JsonProperty("groupBy") DontCodeReportGroupByList groupBy,
        @JsonProperty("limit") Integer limit) {

    @JsonCreator
    public DontCodeReportSection {
    }
}
