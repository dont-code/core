package net.dontcode.core.test;

import net.dontcode.core.repository.DontCodePluginModel;
import net.dontcode.core.repository.DontCodeRepositoryModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class RepositoryModelTest {

    private DontCodeRepositoryModel repository() {
        return new DontCodeRepositoryModel(null, null, "default", "Default Repository", null,
                null, "/api/project", null, null, "apps/host/?repository=default&", null,
                List.of(new DontCodePluginModel("Web", "Web plugin", "1.0.0", null, null)));
    }

    @Test
    public void testAddUpdateAndRemovePlugin() {
        DontCodeRepositoryModel repository = repository();

        DontCodeRepositoryModel added = repository.addPlugin(
                new DontCodePluginModel("Agenda", "Agenda plugin", null, null, null));
        Assertions.assertEquals(2, added.plugins().size());
        Assertions.assertTrue(added.findPlugin("Agenda").isPresent());

        DontCodeRepositoryModel updated = added.updatePlugin("Web",
                new DontCodePluginModel(null, "Updated Web", null, null, null));
        Assertions.assertEquals("Web", updated.findPlugin("Web").orElseThrow().id());
        Assertions.assertEquals("Updated Web", updated.findPlugin("Web").orElseThrow().displayName());

        DontCodeRepositoryModel removed = updated.removePlugin("Agenda");
        Assertions.assertEquals(1, removed.plugins().size());
        Assertions.assertTrue(removed.findPlugin("Agenda").isEmpty());
    }

    @Test
    public void testInvalidPluginOperationsAreRejected() {
        DontCodeRepositoryModel repository = repository();

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                repository.addPlugin(new DontCodePluginModel(null, "No id", null, null, null)));
        Assertions.assertThrows(IllegalStateException.class, () ->
                repository.addPlugin(new DontCodePluginModel("Web", "Duplicate", null, null, null)));
        Assertions.assertThrows(IllegalArgumentException.class, () ->
                repository.updatePlugin("Missing", new DontCodePluginModel(null, "Missing", null, null, null)));
        Assertions.assertThrows(IllegalArgumentException.class, () -> repository.removePlugin("Missing"));
    }
}
