package net.dontcode.core.test;

import net.dontcode.core.project.DontCodeProjectCreationType;
import net.dontcode.core.project.DontCodeProjectEntity;
import net.dontcode.core.project.DontCodeProjectModel;
import net.dontcode.core.project.DontCodeProjectWorkflow;
import net.dontcode.core.repository.DontCodeRepositoryModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Map;

public class JsonMappingTest {

    @Test
    public void testJsonSimpleSupport () throws IOException, URISyntaxException {
        URL url = Thread.currentThread().getContextClassLoader().getResource("projects/simple-project.json");
        String jsonProject= Files.readString(Path.of (url.toURI()));

        DontCodeProjectModel read=Utils.fromJsonToObject(jsonProject, DontCodeProjectModel.class);
        Assertions.assertNotNull (read);
        Assertions.assertNotNull(read.content().creation().name());
        Assertions.assertEquals(DontCodeProjectCreationType.application, read.content().creation().type());
        DontCodeProjectEntity[] entities = read.content().creation().entities();
        Assertions.assertEquals(1, entities.length);
        Assertions.assertEquals(2, entities[0].fields().length);

    }

    @Test
    public void testJsonWorkflowSupport () throws IOException, URISyntaxException {
        URL url = Thread.currentThread().getContextClassLoader().getResource("projects/workflow-project.json");
        String jsonProject= Files.readString(Path.of (url.toURI()));

        DontCodeProjectModel read=Utils.fromJsonToObject(jsonProject, DontCodeProjectModel.class);
        Assertions.assertNotNull (read);
        Assertions.assertNotNull(read.content().creation().name());
        Assertions.assertEquals(DontCodeProjectCreationType.application, read.content().creation().type());
        Collection<DontCodeProjectWorkflow> workflows = read.content().creation().workflows().values();
        Assertions.assertEquals(2, workflows.size());
        Assertions.assertEquals("Test1",workflows.iterator().next().entity() );



    }

    @Test
    public void testJsonRepositorySupport () throws IOException, URISyntaxException {
        URL url = Thread.currentThread().getContextClassLoader().getResource("repositories/default.json");
        String jsonRepository = Files.readString(Path.of(url.toURI()));

        DontCodeRepositoryModel read = Utils.fromJsonToObject(jsonRepository, DontCodeRepositoryModel.class);

        Assertions.assertNotNull(read);
        Assertions.assertEquals("Default Repository", read.name());
        Assertions.assertEquals("https://dont-code.net/schemas/v1/repository-schema.json", read.schema());
        Assertions.assertEquals("../../api/project", read.projectApiUrl());
        Assertions.assertEquals(2, read.plugins().size());
        Assertions.assertEquals("Web", read.plugins().get(0).id());
        Assertions.assertEquals("Web plugin", read.plugins().get(0).displayName());
        Assertions.assertEquals("../web-plugin/remoteEntry.json", read.plugins().get(0).info().remoteEntry());
        Assertions.assertEquals("fr", read.plugins().get(1).config().get("language"));
    }

    @Test
    public void testJsonRepositoryPreservesDashboardUrls () throws IOException {
        String json = """
                {
                  "name": "Default Repository",
                  "projectApiUrl": "api/project",
                  "generateApiUrl": "api/generate",
                  "applicationHostUrl": "apps/host/?repository=default&",
                  "webSocketUrl": "ws://localhost/generate",
                  "plugins": []
                }
                """;

        DontCodeRepositoryModel read = Utils.fromJsonToObject(json, DontCodeRepositoryModel.class);

        Assertions.assertEquals("api/generate", read.generateApiUrl());
        Assertions.assertEquals("apps/host/?repository=default&", read.applicationHostUrl());
        Assertions.assertEquals("ws://localhost/generate", read.webSocketUrl());
        Assertions.assertEquals("apps/host/?repository=default&", read.forRepository("default").applicationHostUrl());
        Assertions.assertEquals("api/generate", read.withPlugins(read.plugins()).generateApiUrl());
    }

}
