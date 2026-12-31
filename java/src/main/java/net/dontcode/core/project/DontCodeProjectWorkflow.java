package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Optional;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectWorkflow(
        @JsonProperty("entity") String entity,
        @JsonProperty("workflow") DontCodeProjectWorkflowType workflow,
        @JsonProperty("data") DontCodeProjectWorkflowData data,
        @JsonProperty("display") DontCodeProjectWorkflowDisplay display,
        @JsonProperty("selection") DontCodeProjectWorkflowSelection selection,
        @JsonProperty("report") DontCodeProjectWorkflowReport report) {

    @JsonCreator
    public DontCodeProjectWorkflow {
    }

    public DontCodeProjectWorkflow(String entity, DontCodeProjectWorkflowType workflow,
                                   DontCodeProjectWorkflowData data,
                                   DontCodeProjectWorkflowDisplay display,
                                   DontCodeProjectWorkflowSelection selection) {
        this(entity, workflow, data, display, selection, null);
    }

    @JsonIgnore
    Optional<DontCodeProjectWorkflowData> getOptionalData() {
        return Optional.ofNullable(data);
    }

    @JsonIgnore
    Optional<DontCodeProjectWorkflowDisplay> getOptionalDisplay() {
        return Optional.ofNullable(display);
    }

    @JsonIgnore
    Optional<DontCodeProjectWorkflowSelection> getOptionalSelection() {
        return Optional.ofNullable(selection);
    }

    @JsonIgnore
    Optional<DontCodeProjectWorkflowReport> getOptionalReport() {
        return Optional.ofNullable(report);
    }
}
