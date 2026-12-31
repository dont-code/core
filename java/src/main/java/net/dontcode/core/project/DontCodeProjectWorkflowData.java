package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Optional;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectWorkflowData(
        @JsonProperty("sort") Map<String, DontCodeProjectWorkflowDataSort> sort) {

    @JsonCreator
    public DontCodeProjectWorkflowData {
    }

    @JsonIgnore
    Optional<Map<String, DontCodeProjectWorkflowDataSort>> getOptionalSort() {
        return Optional.ofNullable(sort);
    }
}
