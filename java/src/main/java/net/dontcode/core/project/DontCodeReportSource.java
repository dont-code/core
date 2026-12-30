package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Describes where a report reads its data from. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportSource(
        @JsonProperty("entity") String entity,
        @JsonProperty("type") String type,
        @JsonProperty("store") String store,
        @JsonProperty("filters") List<DontCodeReportFilter> filters) {

    @JsonCreator
    public DontCodeReportSource {
    }
}
