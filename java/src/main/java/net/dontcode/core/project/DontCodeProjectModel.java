package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectModel (
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("content") DontCodeProjectContent content,
    @JsonProperty("template") Boolean template,
    @JsonProperty("imgUrl") String imgUrl
) {
    @JsonCreator
    public DontCodeProjectModel {
    }

    public DontCodeProjectModel(String name, String description, DontCodeProjectContent content) {
        this(name, description, content, null, null);
    }
}
