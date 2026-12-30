package net.dontcode.core.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.dontcode.core.project.DontCodeProjectCreationType;
import net.dontcode.core.project.DontCodeProjectEntity;
import net.dontcode.core.project.DontCodeProjectModel;
import net.dontcode.core.project.DontCodeProjectReport;
import net.dontcode.core.project.DontCodeProjectWorkflow;
import net.dontcode.core.project.DontCodeProjectWorkflowDataSortDirection;
import net.dontcode.core.project.DontCodeProjectWorkflowDataSortType;
import net.dontcode.core.project.DontCodeProjectWorkflowReport;
import net.dontcode.core.project.DontCodeProjectWorkflowType;
import net.dontcode.core.project.DontCodeReportDisplayKind;
import net.dontcode.core.project.DontCodeReportFieldPart;
import net.dontcode.core.project.DontCodeReportGraphType;
import net.dontcode.core.project.DontCodeReportSortDirection;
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
    public void testJsonReportSupport () throws IOException, URISyntaxException {
        URL url = Thread.currentThread().getContextClassLoader().getResource("projects/report-project.json");
        String jsonProject = Files.readString(Path.of(url.toURI()));

        DontCodeProjectModel read = Utils.fromJsonToObject(jsonProject, DontCodeProjectModel.class);
        Assertions.assertNotNull(read);
        Assertions.assertEquals(Boolean.FALSE, read.template());
        Assertions.assertEquals("Dont-code users", read.content().creation().sharing().with());

        Map<String, DontCodeProjectReport> reports = read.content().creation().reports();
        Assertions.assertNotNull(reports);
        DontCodeProjectReport report = reports.get("per-year");
        Assertions.assertNotNull(report);
        Assertions.assertEquals("Dons par année", report.title());
        Assertions.assertEquals("TestVersement", report.source().entity());
        Assertions.assertEquals("TestVersement", report.source().type());
        Assertions.assertEquals(true, report.filters().get(0).value());
        Assertions.assertEquals(DontCodeReportFieldPart.Year, report.sortBy().get(0).fieldPart());
        Assertions.assertEquals(DontCodeReportSortDirection.Ascending, report.sortBy().get(0).direction());
        Assertions.assertTrue(report.groupBy().singleObject());
        Assertions.assertEquals(DontCodeReportFieldPart.Year, report.groupBy().groups().get(0).fieldPart());
        Assertions.assertEquals(Boolean.TRUE, report.groupBy().groups().get(0).headerRows());
        Assertions.assertEquals(2, report.groupBy().groups().get(0).aggregates().size());
        Assertions.assertEquals(DontCodeReportDisplayKind.table, report.display().kind());
        Assertions.assertEquals(3, report.display().columns().size());
        Assertions.assertEquals("Montant", report.display().columns().get(0).field());

        Map<String, DontCodeProjectWorkflow> workflows = read.content().creation().workflows();
        Assertions.assertEquals(DontCodeProjectWorkflowType.Report, workflows.get("Per Year Report").workflow());
        Assertions.assertEquals("per-year", workflows.get("Per Year Report").report().name());
        Assertions.assertEquals(DontCodeProjectWorkflowType.ListDetail, workflows.get("Versements").workflow());
        Assertions.assertEquals(DontCodeProjectWorkflowDataSortDirection.descending,
                workflows.get("Versements").data().sort().get("Quand").direction());
        Assertions.assertEquals(DontCodeProjectWorkflowDataSortType.field,
                workflows.get("Versements").data().sort().get("Montant").type());
        Assertions.assertEquals("current-and-after",
                workflows.get("Versements").display().fields().get("Qui"));
        Assertions.assertEquals("current-user",
                workflows.get("Versements").selection().metadata().get("Qui"));

        // Round-trip preserves the report configuration verbatim (no null noise).
        ObjectMapper mapper = new ObjectMapper();
        String serialized = mapper.writeValueAsString(read);
        Assertions.assertFalse(serialized.contains(":null"));
        DontCodeProjectModel roundTrip = mapper.readValue(serialized, DontCodeProjectModel.class);
        Assertions.assertEquals(report.title(), roundTrip.content().creation().reports().get("per-year").title());
        Assertions.assertEquals(DontCodeReportFieldPart.Year,
                roundTrip.content().creation().reports().get("per-year").groupBy().groups().get(0).fieldPart());
        Assertions.assertEquals("per-year",
                roundTrip.content().creation().workflows().get("Per Year Report").report().name());
    }

    @Test
    public void testJsonReportSectionsAndTolerantShapes() throws IOException {
        String json = """
                {
                  "name": "Sales",
                  "description": "Sales report",
                  "content": {
                    "creation": {
                      "name": "Sales",
                      "type": "application",
                      "entities": [{
                        "name": "Sale",
                        "compatibleWith": ["sales"],
                        "fields": [{
                          "name": "shop",
                          "type": "Shop",
                          "reference": { "toType": "Shop", "field": "name", "referenceType": "MANY-TO-ONE" }
                        }]
                      }],
                      "reports": {
                        "dashboard": {
                          "title": "Sales dashboard",
                          "source": { "entity": "Sale", "filters": [] },
                          "groupBy": [
                            { "field": "date", "datePart": "Month", "aggregates": [{ "field": "amount", "operation": "sum" }] }
                          ],
                          "sections": [
                            {
                              "title": "By shop",
                              "display": { "kind": "table", "columns": ["shop", { "field": "amount", "label": "Total" }] },
                              "groupBy": { "field": "shop" },
                              "limit": 10
                            },
                            {
                              "title": "Trend",
                              "display": {
                                "kind": "graph",
                                "type": "line",
                                "xField": "date",
                                "yFields": [{ "field": "amount", "aggregate": "Sum", "label": "Revenue" }],
                                "colors": ["#ff0000"]
                              }
                            }
                          ]
                        }
                      },
                      "workflows": {
                        "Dashboard": {
                          "entity": "Sale",
                          "workflow": "report",
                          "report": {
                            "title": "Inline sales summary",
                            "source": { "entity": "Sale" },
                            "display": { "kind": "list", "fields": ["shop"], "titleField": "shop" }
                          }
                        }
                      }
                    }
                  }
                }""";

        DontCodeProjectModel read = Utils.fromJsonToObject(json, DontCodeProjectModel.class);
        Assertions.assertArrayEquals(new String[]{"sales"}, read.content().creation().entities()[0].compatibleWith());
        Assertions.assertEquals("ManyToOne",
                read.content().creation().entities()[0].fields()[0].reference().referenceType().getValue());

        DontCodeProjectReport report = read.content().creation().reports().get("dashboard");
        Assertions.assertFalse(report.groupBy().singleObject());
        Assertions.assertEquals(DontCodeReportFieldPart.Month, report.groupBy().groups().get(0).fieldPart());
        Assertions.assertEquals(2, report.sections().size());
        Assertions.assertEquals("shop", report.sections().get(0).display().columns().get(0).field());
        Assertions.assertEquals("Total", report.sections().get(0).display().columns().get(1).label());
        Assertions.assertTrue(report.sections().get(0).groupBy().singleObject());
        Assertions.assertEquals(10, report.sections().get(0).limit());
        Assertions.assertEquals(DontCodeReportGraphType.line, report.sections().get(1).display().type());
        Assertions.assertEquals("Revenue", report.sections().get(1).display().yFields().get(0).label());

        DontCodeProjectWorkflowReport inline = read.content().creation().workflows().get("Dashboard").report();
        Assertions.assertNull(inline.name());
        Assertions.assertNotNull(inline.inline());
        Assertions.assertEquals("Inline sales summary", inline.inline().title());
        Assertions.assertEquals("shop", inline.inline().display().fields().get(0).field());

        ObjectMapper mapper = new ObjectMapper();
        String serialized = mapper.writeValueAsString(read);
        Assertions.assertTrue(serialized.contains("\"workflow\":\"report\""));
        DontCodeProjectModel roundTrip = mapper.readValue(serialized, DontCodeProjectModel.class);
        Assertions.assertEquals("Inline sales summary",
                roundTrip.content().creation().workflows().get("Dashboard").report().inline().title());
        Assertions.assertEquals("Month",
                roundTrip.content().creation().reports().get("dashboard").groupBy().groups().get(0).fieldPart().getValue());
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
