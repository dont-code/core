package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectWorkflowDisplay(@JsonProperty("fields") Map<String, String> fields) {

    @JsonCreator
    public DontCodeProjectWorkflowDisplay {
    }

    public DontCodeProjectWorkflowDisplay() {
        this(null);
    }
}
