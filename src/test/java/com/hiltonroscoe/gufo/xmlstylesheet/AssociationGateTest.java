package com.hiltonroscoe.gufo.xmlstylesheet;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The processing instruction, the style sheet, and the association are three
 * classes. The href is an IRI individual. The spine imports the IRI ontology.
 * XML stays a citation. Alignment uses markup:alignsWith.
 * The example module is loaded first. Its import of the spine is mapped here,
 * so the gate does not treat the example module as the spine document.
 */
class AssociationGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xmlss#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String IRI = "https://hiltonroscoe.com/ns/gufo/iri#";
    private static final String URI = "https://hiltonroscoe.com/ns/gufo/uri#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void associationPassesTheGlobalGate() throws Exception {
        String spine = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(spine.contains("owl:imports <" + IRI + ">"), "the spine imports the IRI ontology");
        assertFalse(spine.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"));
        assertFalse(spine.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"));

        for (String relative : List.of(
                "ontology/association.ttl",
                "ontology/association-abox.ttl",
                "ontology/alignment.ttl")) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"), relative);
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"), relative);
            assertFalse(text.contains("xmlss:IRI a owl:Class"), relative);
            assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/xml#Element"), relative);
            assertFalse(text.contains("xmlss:Element"), relative);
            assertFalse(text.contains("xmlss:Template"), relative);
        }
        String association = Files.readString(ROOT.resolve("ontology/association.ttl"), StandardCharsets.UTF_8);
        assertTrue(association.contains("owl:imports <" + NS + ">"));
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertTrue(alignment.contains("markup:alignsWith"));
        assertTrue(alignment.contains("https://hiltonroscoe.com/ns/gufo/xml#ProcessingInstruction"));
        assertTrue(alignment.contains("https://hiltonroscoe.com/ns/gufo/xml#Document"));

        var cqs = CqCatalog.read(ROOT.resolve("cq/association-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path iri = ROOT.resolve("..").resolve("gufo-rfc3987-iri").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path uri = ROOT.resolve("..").resolve("gufo-rfc3986-uri").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        Path spineFile = ROOT.resolve("ontology/foundational.ttl");
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);
        assertTrue(Files.isRegularFile(iri), "sibling ontology is required and was not found: " + iri);
        assertTrue(Files.isRegularFile(uri), "sibling ontology is required and was not found: " + uri);

        var files = List.of(
                ROOT.resolve("ontology/association-abox.ttl"),
                ROOT.resolve("ontology/association.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(NS, spineFile),
                new SupportOntology(IRI, iri),
                new SupportOntology(URI, uri)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
