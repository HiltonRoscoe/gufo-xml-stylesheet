# gUFO-Associating Style Sheets with XML documents

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xmlss#`. Turtle prefix `xmlss`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Pin: Associating Style Sheets with XML documents Version 1.0 (Second Edition), W3C Recommendation 28 October 2010, in `references/REC-xml-stylesheet-20101028.html`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. The recommendation uses lowercase requirement words, so the provision table is empty. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

The spine imports gUFO, markup, and `https://hiltonroscoe.com/ns/gufo/iri#` (RFC 3987, January 2005). The href is an IRI individual. This ontology does not declare a second IRI class. The XML bibliographic entry is November 2008 at the undated latest-version IRI, so XML is a citation plus `markup:alignsWith`, not an import. The processing instruction is not a style sheet and not an XSLT template. The association is a relator between the document and the style sheet.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xmlss:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/REC-xml-stylesheet-20101028.html
ontology/foundational.ttl         spine. Imports gUFO, markup, and the IRI ontology. No domain class
ontology/association.ttl          instruction, style sheet, association, pseudo-attributes
ontology/association-abox.ttl     examples, including the href individuals
ontology/alignment.ttl            markup:alignsWith for the document and the processing instruction
ontology/citations.ttl            edition records. Not imported by the spine
ontology/clauses.ttl              leaf manifest
ontology/coverage.ttl             one Coverage- entry per leaf
ontology/extracted-manifest.txt   re-extraction of the pinned HTML
ontology/provisions.tsv           empty requirement table
cq/                               competency-question catalogs the gate executes
docs/clause-map.md                clause to phase map
tests are under src/test/java
ci/gate.ps1
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
