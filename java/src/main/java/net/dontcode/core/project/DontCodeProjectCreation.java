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
public record DontCodeProjectCreation(
        @JsonProperty("name") String name,
        @JsonProperty("type") DontCodeProjectCreationType type,
        @JsonProperty("entities") DontCodeProjectEntity[] entities,
        @JsonProperty("workflows") Map<String, DontCodeProjectWorkflow> workflows,
        @JsonProperty("reports") Map<String, DontCodeProjectReport> reports,
        @JsonProperty("sharing") DontCodeProjectSharing sharing) {

    @JsonCreator
    public DontCodeProjectCreation {
    }

    public DontCodeProjectCreation(String name, DontCodeProjectCreationType type,
                                   DontCodeProjectEntity[] entities,
                                   Map<String, DontCodeProjectWorkflow> workflows) {
        this(name, type, entities, workflows, null, null);
    }

    @JsonIgnore
    Optional<Map<String, DontCodeProjectWorkflow>> getOptionalWorkflows() {
        return Optional.ofNullable(workflows);
    }

    @JsonIgnore
    Optional<Map<String, DontCodeProjectReport>> getOptionalReports() {
        return Optional.ofNullable(reports);
    }

    @JsonIgnore
    Optional<DontCodeProjectSharing> getOptionalSharing() {
        return Optional.ofNullable(sharing);
    }
}
