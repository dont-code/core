package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Optional;

/**
 * A complete, serializable description of a report (matches the xt-components
 * {@code ReportDefinition} schema).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectReport(
        @JsonProperty("id") String id,
        @JsonProperty("title") String title,
        @JsonProperty("description") String description,
        @JsonProperty("source") DontCodeReportSource source,
        @JsonProperty("filters") List<DontCodeReportFilter> filters,
        @JsonProperty("sortBy") List<DontCodeReportSort> sortBy,
        @JsonProperty("groupBy") DontCodeReportGroupByList groupBy,
        @JsonProperty("limit") Integer limit,
        @JsonProperty("display") DontCodeReportDisplay display,
        @JsonProperty("sections") List<DontCodeReportSection> sections) {

    @JsonCreator
    public DontCodeProjectReport {
    }

    @JsonIgnore
    public Optional<DontCodeReportDisplay> getOptionalDisplay() {
        return Optional.ofNullable(display);
    }

    @JsonIgnore
    public Optional<List<DontCodeReportSection>> getOptionalSections() {
        return Optional.ofNullable(sections);
    }
}
