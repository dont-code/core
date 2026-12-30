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
public record DontCodeProjectWorkflowSelection(
        @JsonProperty("field") DontCodeProjectWorkflowSelectionField field,
        @JsonProperty("metadata") Map<String, String> metadata) {

    @JsonCreator
    public DontCodeProjectWorkflowSelection {
    }

    public DontCodeProjectWorkflowSelection(DontCodeProjectWorkflowSelectionField field) {
        this(field, null);
    }

    @JsonIgnore
    Optional<DontCodeProjectWorkflowSelectionField> getOptionalField() {
        return Optional.ofNullable(field);
    }
}
