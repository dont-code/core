package net.dontcode.core.repository;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

/**
 * Loading information of a repository plugin.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DontCodePluginInfoModel(
        @JsonProperty("remote-entry") @JsonAlias("remoteEntry") @JsonbProperty("remote-entry") String remoteEntry
) {
    @JsonbCreator
    public DontCodePluginInfoModel(@JsonbProperty("remote-entry") String remoteEntry) {
        this.remoteEntry = remoteEntry;
    }
}
